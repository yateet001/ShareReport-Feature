package com.visa.Embed.Repository;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.visa.Embed.Common.MessageConstants;
import com.visa.Embed.Common.SQLConstants;
import com.visa.Embed.Interface.IExecuteProcedure;
import com.visa.Embed.Interface.IReportSubscriptionRepository;
import com.visa.Embed.Interface.IUtilityService;
import com.visa.Embed.Model.ParameterMapping;
import com.visa.Embed.Model.ParameterValue;
import com.visa.Embed.Model.ReportSubscriptionGet;
import com.visa.Embed.Model.ReportSubscriptionPostVisual;
import com.visa.Embed.Model.Subscriber;
import com.visa.Embed.Model.VisualSubscriptionModelExtended;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.server.ResponseStatusException;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

@Repository
public class ReportSubscriptionRepository implements IReportSubscriptionRepository {

    private final IExecuteProcedure executeProcedure;
    private final IUtilityService utilityService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String DATE_PATTERN = "MM/dd/yyyy hh:mm a"; // C# "tt" -> Java 'a'
    private static final Locale LOCALE_US = Locale.US;

    @Autowired
    public ReportSubscriptionRepository(IExecuteProcedure executeProcedure, IUtilityService utilityService) {
        this.executeProcedure = executeProcedure;
        this.utilityService = utilityService;
        Locale.setDefault(LOCALE_US);
    }

    // -----------------------------
    // Helpers
    // -----------------------------

    private Date parseNullableUsDate(String s) {
        if (StringUtils.isBlank(s)) return null;
        try {
            return new SimpleDateFormat(DATE_PATTERN, LOCALE_US).parse(s);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date: " + s, e);
        }
    }

    private String formatUsDate(LocalDateTime localDateTime) {
        if (Objects.isNull(localDateTime)) return null;
        return new SimpleDateFormat(DATE_PATTERN, LOCALE_US).format(localDateTime);
    }

    private <T> List<T> readJsonList(String json, TypeReference<List<T>> type) {
        if (StringUtils.isBlank(json)) return null;
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            throw new RuntimeException("JSON parse error", e);
        }
    }

    private <T> T readJson(String json, Class<T> type) {
        if (StringUtils.isBlank(json)) return null;
        try {
            return objectMapper.readValue(json, type);
        } catch (Exception e) {
            throw new RuntimeException("JSON parse error", e);
        }
    }

    private String writeJson(Object o) {
        if (o == null) return null;
        try {
            return objectMapper.writeValueAsString(o);
        } catch (Exception e) {
            throw new RuntimeException("JSON serialize error", e);
        }
    }

    private boolean safeBoolean(Object v) {
        if (v == null) return false;
        if (v instanceof Boolean b) return b;
        return Boolean.parseBoolean(String.valueOf(v));
    }

    private UUID toUUID(Object v) {
        if (v == null) return null;
        return UUID.fromString(String.valueOf(v));
    }

    private String str(Object v) {
        return v == null ? null : String.valueOf(v);
    }

    private String strOrEmpty(Object v) {
        return v == null ? "" : String.valueOf(v);
    }

    // -----------------------------
    // Methods
    // -----------------------------

//    @Override
    public CompletableFuture<UUID> getReportId(UUID reportSubscriptionId, UUID createdByUserId) {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.REPORT_SUBSCRIPTION_ID, reportSubscriptionId.toString());
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString().toLowerCase());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> futureRows = executeProcedure.executeReadProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            List<Map<String, Object>> rows = null;
			try {
				rows = futureRows.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            if (rows.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                        MessageConstants.REPORT_SUBSCRIPTION_ID_NOT_EXIST_OR_NO_ACCESS);
            }
            Map<String, Object> row = rows.get(0);
            // C# used nameof(reportId) - assuming column is "reportId" (case-insensitive DB)
            return UUID.fromString(str(row.get("reportId")));
        });
    }

    @Override
    public CompletableFuture<List<ReportSubscriptionGet>> getReportSubscription(UUID createdByUserId, UUID reportId) {
        return CompletableFuture.supplyAsync(() -> {
            // Look up report parameter columns once (like C# did)
            Map<String, Object> rpParams = new HashMap<>();
            rpParams.put(SQLConstants.REPORT_ID, reportId.toString().toLowerCase());
            rpParams.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            Set<String> reportParameterColumns = new HashSet<>();
            try {
                CompletableFuture<List<Map<String, Object>>> futurerpRows =
                        executeProcedure.executeReadProcedure(rpParams, SQLConstants.REPORT_PARAMETERS_DETAILS_SP);
                List<Map<String,Object>> rpRows=futurerpRows.get();
                if (!rpRows.isEmpty()) {
                    String json = str(rpRows.get(0).get("ReportParameter"));
                    List<ParameterMapping> mappings =
                            readJsonList(json, new TypeReference<List<ParameterMapping>>() {});
                    if (mappings != null) {
                        for (ParameterMapping m : mappings) {
                            if (m != null && StringUtils.isNotBlank(m.getColumnName())) {
                                reportParameterColumns.add(m.getColumnName());
                            }
                        }
                    }
                }
            }catch (ExecutionException e) {
                throw new RuntimeException("Error executing procedure", e);
            } catch (RuntimeException ex) {
                // Mirror the C# catch on specific messages by letting common errors through.
                String msg = ex.getMessage();
                if (msg == null ||
                    !(msg.contains("404, Report parameter does not exist for this report.")
                      || msg.contains("400, Invalid report type. Only \"PaginatedReport\" reports are allowed."))) {
                    throw ex;
                }
                // else ignore and proceed with no reportParameterColumns
            } catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString().toLowerCase());
            p.put(SQLConstants.REPORT_ID, reportId.toString().toLowerCase());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> futureRows = executeProcedure.executeReadProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            List<Map<String, Object>> rows = null;
			try {
				rows = futureRows.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            List<ReportSubscriptionGet> list = new ArrayList<>();

            for (Map<String, Object> r : rows) {
                ReportSubscriptionGet s = new ReportSubscriptionGet();

                s.setReportSubscriptionId(toUUID(r.get("ReportSubscriptionId")));
                s.setSubscriptionName(str(r.get("SubscriptionName")));
                s.setReportId(toUUID(r.get("ReportId")));
                s.setBookmarkState(str(r.get("BookmarkState")));
                s.setSchedule(str(r.get("Schedule")));
                s.setSubject(str(r.get("Subject")));
                s.setContent(str(r.get("Content")));
                s.setCreatedByUserEmail(str(r.get("CreatedByUserEmail")));
                s.setCreatedByUserId(toUUID(r.get("CreatedByUserId")));
                s.setActive(safeBoolean(r.get("IsActive")));
                s.setReportPageName(str(r.get("ReportPageName")));
                s.setTimeZone(str(r.get("TimeZone")));
                s.setHasAttachment(safeBoolean(r.get("HasAttachment")));
                s.setExportFormat(str(r.get("ExportFormat")));

                // ReportParameter as List<ParameterValue>
                String rpJson = str(r.get("ReportParameter"));
                List<ParameterValue> reportParamValues =
                        readJsonList(rpJson, new TypeReference<List<ParameterValue>>() {});
                s.setReportParameter(reportParamValues);

                // areValidReportParameters: compare column names
                boolean areValid = true;
                if (StringUtils.isNotBlank(rpJson)) {
                    Set<String> subscriptionParameters = new HashSet<>();
                    if (reportParamValues != null) {
                        for (ParameterValue pv : reportParamValues) {
                            if (pv != null && StringUtils.isNotBlank(pv.getName())) {
                                subscriptionParameters.add(pv.getName());
                            }
                        }
                    }
                    areValid = reportParameterColumns.equals(subscriptionParameters);
                }
                s.setAreValidReportParameters(areValid);

                // Dates
                Date startDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (startDate != null) {
                    s.setStartDateTime(startDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setStartDateTime(null);
                }
                //s.setStartDateTime(parseNullableUsDate(str(r.get("StartDateTime"))));
                Date endDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (endDate != null) {
                    s.setEndDateTime(endDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setEndDateTime(null);
                }
                //s.setEndDateTime(parseNullableUsDate(str(r.get("EndDateTime"))));

                // Subscribers (Emails + Ids, semicolon separated)
                String subscribersEmailsStr = str(r.get("Subscribers"));
                String subscribersIdsStr = str(r.get("SubscribersId"));
                if (StringUtils.isNotBlank(subscribersEmailsStr)) {
                    String[] emails = subscribersEmailsStr.split(";");
                    String[] ids = StringUtils.isNotBlank(subscribersIdsStr) ? subscribersIdsStr.split(";") : null;
                    List<Subscriber> subs = s.getSubscribers();
                    if (subs == null) subs = new ArrayList<>();
                    int max = ids != null ? Math.min(emails.length, ids.length) : emails.length;
                    for (int i = 0; i < max; i++) {
                        Subscriber sub = new Subscriber();
                        sub.setEmail(StringUtils.trimToNull(emails[i]));
                        if (ids != null && i < ids.length) {
                            sub.setId(StringUtils.trimToNull(ids[i]));
                        }
                        subs.add(sub);
                    }
                    s.setSubscribers(subs);
                }

                // Visual attachment
                s.setHasVisualAttachment(safeBoolean(r.get("HasVisualAttachment")));
                s.setVisualSubscription(readJson(str(r.get("VisualAttachment")), VisualSubscriptionModelExtended.class));

                // DAXQuery
                s.setDaxQuery(StringUtils.defaultIfBlank(str(r.get("DAXQuery")), str(r.get("DAXQuery"))));

                list.add(s);
            }
            return list;
        });
    }

    @Override
    public CompletableFuture<ReportSubscriptionGet> getReportSubscription(UUID reportSubscriptionId) {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.REPORT_SUBSCRIPTION_ID, reportSubscriptionId.toString().toLowerCase());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> futureRows = executeProcedure.executeReadProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            List<Map<String, Object>> rows = null;
			try {
				rows = futureRows.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            if (rows.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, MessageConstants.SUBSCRIPTION_MISSING);
            }

            ReportSubscriptionGet s = new ReportSubscriptionGet();
            for (Map<String, Object> r : rows) {
                s.setReportSubscriptionId(toUUID(r.get("ReportSubscriptionId")));
                s.setSubscriptionName(str(r.get("SubscriptionName")));
                s.setReportId(toUUID(r.get("ReportId")));
                s.setBookmarkState(str(r.get("BookmarkState")));
                s.setSchedule(str(r.get("Schedule")));
                s.setSubject(str(r.get("Subject")));
                s.setContent(str(r.get("Content")));
                s.setCreatedByUserEmail(str(r.get("CreatedByUserEmail")));
                s.setCreatedByUserId(toUUID(r.get("CreatedByUserId")));
                s.setActive(safeBoolean(r.get("IsActive")));
                s.setReportPageName(str(r.get("ReportPageName")));
                
                //date
                Date startDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (startDate != null) {
                    s.setStartDateTime(startDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setStartDateTime(null);
                }
                Date endDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (endDate != null) {
                    s.setEndDateTime(endDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setEndDateTime(null);
                }
                
//                s.setStartDateTime(parseNullableUsDate(str(r.get("StartDateTime"))));
//                s.setEndDateTime(parseNullableUsDate(str(r.get("EndDateTime"))));
                s.setTimeZone(str(r.get("TimeZone")));
                s.setReportParameter(readJsonList(str(r.get("ReportParameter")),
                        new TypeReference<List<ParameterValue>>() {}));
                s.setHasAttachment(safeBoolean(r.get("HasAttachment")));
                s.setRecipientSpecific(safeBoolean(r.get("IsRecipientSpecific")));
                s.setExportFormat(str(r.get("ExportFormat")));

                // Subscribers
                String subscribersEmailsStr = str(r.get("Subscribers"));
                String subscribersIdsStr = str(r.get("SubscribersId"));
                if (StringUtils.isNotBlank(subscribersEmailsStr)) {
                    String[] emails = subscribersEmailsStr.split(";");
                    String[] ids = StringUtils.isNotBlank(subscribersIdsStr) ? subscribersIdsStr.split(";") : null;
                    List<Subscriber> subs = s.getSubscribers();
                    if (subs == null) subs = new ArrayList<>();
                    int max = ids != null ? Math.min(emails.length, ids.length) : emails.length;
                    for (int i = 0; i < max; i++) {
                        Subscriber sub = new Subscriber();
                        sub.setEmail(StringUtils.trimToNull(emails[i]));
                        if (ids != null && i < ids.length) {
                            sub.setId(StringUtils.trimToNull(ids[i]));
                        }
                        subs.add(sub);
                    }
                    s.setSubscribers(subs);
                }

                s.setHasVisualAttachment(safeBoolean(r.get("HasVisualAttachment")));
                s.setVisualSubscription(readJson(str(r.get("VisualAttachment")), VisualSubscriptionModelExtended.class));
                s.setDaxQuery(StringUtils.defaultIfBlank(str(r.get("DAXQuery")), null));
            }
            return s;
        });
    }

    @Override
    public CompletableFuture createReportSubscription(
            ReportSubscriptionPostVisual data,
            UUID createdByUserId,
            String createdByUserName,
            UUID reportId,
            String visualSubscriptionDAXQuery) {

        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString());
            p.put(SQLConstants.CREATED_BY_USER_NAME, createdByUserName);
            p.put(SQLConstants.SUBSCRIPTION_NAME, str(data.getSubscriptionName()));
            p.put(SQLConstants.REPORT_ID, reportId.toString());
            p.put(SQLConstants.BOOKMARK_STATE, StringUtils.defaultIfBlank(data.getBookmarkState(), null));
            p.put(SQLConstants.SUBJECT, data.getSubject());
            p.put(SQLConstants.CONTENT, data.getContent());
            p.put(SQLConstants.SUBSCRIBERS, data.getSubscribers() == null ? null :
                    String.join(";", data.getSubscribers().stream().map(Subscriber::getEmail).toList()));
            p.put(SQLConstants.SUBSCRIBERS_ID, data.getSubscribers() == null ? null :
                    String.join(";", data.getSubscribers().stream().map(Subscriber::getId).toList()));
            p.put(SQLConstants.SCHEDULE, data.getSchedule());
            p.put(SQLConstants.IS_ACTIVE, data.isActive());
            p.put(SQLConstants.REPORT_PAGE_NAME, StringUtils.defaultIfBlank(data.getReportPageName(), null));
            p.put(SQLConstants.REPORT_SUBSCRIPTION_START_DATE, formatUsDate(data.getStartDateTime()));
            p.put(SQLConstants.REPORT_SUBSCRIPTION_END_DATE, formatUsDate(data.getEndDateTime()));
            p.put(SQLConstants.TIME_ZONE, data.getTimeZone());
            p.put(SQLConstants.REPORT_PARAMETERS, (data.getReportParameter() == null || data.getReportParameter().isEmpty())
                    ? null : writeJson(data.getReportParameter()));
            p.put(SQLConstants.HAS_ATTACHMENT, data.isHasAttachment());
            p.put(SQLConstants.HAS_VISUAL_ATTACHMENT, data.isHasVisualAttachment());
            p.put(SQLConstants.VISUAL_SUBSCRIPTION, data.getVisualSubscription() == null ? null : writeJson(data.getVisualSubscription()));
            p.put(SQLConstants.DAXQUERY, StringUtils.isBlank(visualSubscriptionDAXQuery) ? null : visualSubscriptionDAXQuery);
            p.put(SQLConstants.EXPORT_FORMAT, data.getExportFormat());
            p.put(SQLConstants.IS_RECIPIENT_SPECIFIC, data.isRecipientSpecific());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.INSERT);

            return executeProcedure.executeOutputWriteProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
        });
    }

    @Override
    public CompletableFuture<Void> updateReportSubscription(
            ReportSubscriptionPostVisual reportSubscription,
            UUID reportSubscriptionId,
            UUID createdByUserId,
            String createdByUserName,
            UUID reportId,
            String visualSubscriptionDAXQuery) {

        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString());
            p.put(SQLConstants.CREATED_BY_USER_NAME, createdByUserName);
            p.put(SQLConstants.REPORT_ID, reportId.toString());
            p.put(SQLConstants.REPORT_SUBSCRIPTION_ID, reportSubscriptionId.toString());
            p.put(SQLConstants.SUBSCRIPTION_NAME, StringUtils.defaultIfBlank(reportSubscription.getSubscriptionName(), null));
            p.put(SQLConstants.BOOKMARK_STATE, StringUtils.defaultIfBlank(reportSubscription.getBookmarkState(), null));
            p.put(SQLConstants.SUBJECT, StringUtils.defaultIfBlank(reportSubscription.getSubject(), null));
            p.put(SQLConstants.CONTENT, StringUtils.defaultIfBlank(reportSubscription.getContent(), null));
            p.put(SQLConstants.SUBSCRIBERS, (reportSubscription.getSubscribers() == null || reportSubscription.getSubscribers().isEmpty())
                    ? null : String.join(";", reportSubscription.getSubscribers().stream().map(Subscriber::getEmail).toList()));
            p.put(SQLConstants.SUBSCRIBERS_ID, (reportSubscription.getSubscribers() == null || reportSubscription.getSubscribers().isEmpty())
                    ? null : String.join(";", reportSubscription.getSubscribers().stream().map(Subscriber::getId).toList()));
            p.put(SQLConstants.SCHEDULE, StringUtils.defaultIfBlank(reportSubscription.getSchedule(), null));
            p.put(SQLConstants.IS_ACTIVE, reportSubscription.isActive());
            p.put(SQLConstants.REPORT_PAGE_NAME, StringUtils.defaultIfBlank(reportSubscription.getReportPageName(), null));
            p.put(SQLConstants.REPORT_SUBSCRIPTION_START_DATE, formatUsDate(reportSubscription.getStartDateTime()));
            p.put(SQLConstants.REPORT_SUBSCRIPTION_END_DATE, formatUsDate(reportSubscription.getEndDateTime()));
            p.put(SQLConstants.TIME_ZONE, StringUtils.defaultIfBlank(reportSubscription.getTimeZone(), null));
            p.put(SQLConstants.REPORT_PARAMETERS, (reportSubscription.getReportParameter() == null || reportSubscription.getReportParameter().isEmpty())
                    ? null : writeJson(reportSubscription.getReportParameter()));
            p.put(SQLConstants.HAS_ATTACHMENT, reportSubscription.isHasAttachment());
            p.put(SQLConstants.HAS_VISUAL_ATTACHMENT, reportSubscription.isHasVisualAttachment());
            p.put(SQLConstants.VISUAL_SUBSCRIPTION, reportSubscription.getVisualSubscription() == null ? null : writeJson(reportSubscription.getVisualSubscription()));
            p.put(SQLConstants.DAXQUERY, StringUtils.isBlank(visualSubscriptionDAXQuery) ? null : visualSubscriptionDAXQuery);
            p.put(SQLConstants.IS_RECIPIENT_SPECIFIC, reportSubscription.isRecipientSpecific());
            p.put(SQLConstants.EXPORT_FORMAT, reportSubscription.getExportFormat());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.UPDATE);

            CompletableFuture<Integer> futureResult = executeProcedure.executeWriteProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            Integer result = null;
			try {
				result = futureResult.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            if (result <= 0) {
                throw new ResponseStatusException(HttpStatus.NOT_MODIFIED, MessageConstants.DATA_NOT_UPDATED);
            }
            return null;
        });
    }

    @Override
    public CompletableFuture<Void> deleteReportSubscription(UUID reportSubscriptionId, UUID createdByUserId, UUID reportId) {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString());
            p.put(SQLConstants.REPORT_ID, reportId.toString());
            p.put(SQLConstants.REPORT_SUBSCRIPTION_ID, reportSubscriptionId.toString());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.DELETE);

            CompletableFuture<Integer> futureResult = executeProcedure.executeWriteProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            Integer result = null;
			try {
				result = futureResult.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            if (result <= 0) {
                throw new ResponseStatusException(HttpStatus.NOT_MODIFIED, MessageConstants.DATA_NOT_DELETED);
            }
            return null;
        });
    }

    @Override
    public CompletableFuture<List<ReportSubscriptionGet>> getReportSubscriptionForUser(UUID createdByUserId) {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.CREATED_BY_USER_ID, createdByUserId.toString().toLowerCase());
            p.put(SQLConstants.STATEMENT_TYPE, SQLConstants.SELECT);

            CompletableFuture<List<Map<String, Object>>> futureRows = executeProcedure.executeReadProcedure(p, SQLConstants.REPORTSUBSCRIPTION_SP);
            List<Map<String, Object>> rows = null;
			try {
				rows = futureRows.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            List<ReportSubscriptionGet> list = new ArrayList<>();

            for (Map<String, Object> r : rows) {
                ReportSubscriptionGet s = new ReportSubscriptionGet();
                s.setReportSubscriptionId(toUUID(r.get("ReportSubscriptionId")));
                s.setSubscriptionName(str(r.get("SubscriptionName")));
                s.setReportId(toUUID(r.get("ReportId")));
                s.setBookmarkState(str(r.get("BookmarkState")));
                s.setSchedule(str(r.get("Schedule")));
                s.setSubject(str(r.get("Subject")));
                s.setContent(str(r.get("Content")));
                s.setCreatedByUserEmail(str(r.get("CreatedByUserEmail")));
                s.setCreatedByUserId(toUUID(r.get("CreatedByUserId")));
                s.setActive(safeBoolean(r.get("IsActive")));
                s.setReportPageName(str(r.get("ReportPageName")));
                
              //date
                Date startDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (startDate != null) {
                    s.setStartDateTime(startDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setStartDateTime(null);
                }
                Date endDate = parseNullableUsDate(str(r.get("StartDateTime")));
                if (endDate != null) {
                    s.setEndDateTime(endDate.toInstant()
                                           .atZone(ZoneId.systemDefault())
                                           .toLocalDateTime());
                } else {
                    s.setEndDateTime(null);
                }
//                s.setStartDateTime(parseNullableUsDate(str(r.get("StartDateTime"))));
//                s.setEndDateTime(parseNullableUsDate(str(r.get("EndDateTime"))));
                s.setTimeZone(str(r.get("TimeZone")));
                s.setReportParameter(readJsonList(str(r.get("ReportParameter")),
                        new TypeReference<List<ParameterValue>>() {}));
                s.setHasAttachment(safeBoolean(r.get("HasAttachment")));
                s.setExportFormat(str(r.get("ExportFormat")));
                s.setRecipientSpecific(safeBoolean(r.get("IsRecipientSpecific")));

                // Subscribers
                String subscribersEmailsStr = str(r.get("Subscribers"));
                String subscribersIdsStr = str(r.get("SubscribersId"));
                if (StringUtils.isNotBlank(subscribersEmailsStr)) {
                    String[] emails = subscribersEmailsStr.split(";");
                    String[] ids = StringUtils.isNotBlank(subscribersIdsStr) ? subscribersIdsStr.split(";") : null;
                    List<Subscriber> subs = new ArrayList<>();
                    int max = ids != null ? Math.min(emails.length, ids.length) : emails.length;
                    for (int i = 0; i < max; i++) {
                        Subscriber sub = new Subscriber();
                        sub.setEmail(StringUtils.trimToNull(emails[i]));
                        if (ids != null && i < ids.length) {
                            sub.setId(StringUtils.trimToNull(ids[i]));
                        }
                        subs.add(sub);
                    }
                    s.setSubscribers(subs);
                }

                s.setHasVisualAttachment(safeBoolean(r.get("HasVisualAttachment")));
                s.setVisualSubscription(readJson(str(r.get("VisualAttachment")), VisualSubscriptionModelExtended.class));
                s.setDaxQuery(StringUtils.defaultIfBlank(str(r.get("DAXQuery")), null));

                list.add(s);
            }
            return list;
        });
    }

    @Override
    public CompletableFuture<List<String>> getUserDatasetRLSRoles(UUID userId, UUID tenantId, UUID assetId) {
        return CompletableFuture.supplyAsync(() -> {
            Map<String, Object> p = new HashMap<>();
            p.put(SQLConstants.USER_ID, userId.toString().toLowerCase());
            p.put(SQLConstants.TENANT_ID, tenantId.toString().toLowerCase());
            p.put(SQLConstants.ASSET_ID, assetId.toString().toLowerCase());

            CompletableFuture<List<Map<String, Object>>> futureRows = executeProcedure.executeReadProcedure(p, SQLConstants.USERDATASETROLES_SP);
            List<Map<String, Object>> rows = null;
			try {
				rows = futureRows.get();
			} catch (InterruptedException | ExecutionException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
            List<String> roles = new ArrayList<>();
            for (Map<String, Object> r : rows) {
                String roleName = str(r.get("RlsRole"));
                if (StringUtils.isNotBlank(roleName)) {
                    String[] split = roleName.split(",");
                    for (String s : split) {
                        if (StringUtils.isNotBlank(s)) {
                            roles.add(s.trim());
                        }
                    }
                }
            }
            return roles;
        });
    }

    @Override
    public CompletableFuture<List<String>> getDMVResult(String query, String tenantId, String datasetName) {
        // The .NET code used Microsoft.AnalysisServices.AdomdClient (not available in Java).
        // In Java, you typically connect to the Power BI XMLA endpoint using olap4j (XMLA).
        // Implement with olap4j-xmla or a service wrapper in utilityService.
        // Leaving a clear exception to implement with your environment.
        return CompletableFuture.supplyAsync(() -> {
            throw new UnsupportedOperationException(
                "Implement DMV execution via XMLA/olap4j against Power BI XMLA endpoint using utilityService.getConnectionString(...)");
        });
    }
}
