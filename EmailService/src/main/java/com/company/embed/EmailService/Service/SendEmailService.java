package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Constants.EmailConstants;
import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Interface.ISendEmailService;
import com.company.embed.EmailService.Model.MailBody;
import com.company.embed.EmailService.Model.MessageModel;
import com.company.embed.EmailService.Model.ReportSubscription;
import com.company.embed.EmailService.Model.SendEmailModel;
import com.company.embed.EmailService.Repository.ConfigurationRepository;
import com.company.embed.EmailService.Repository.SendEmailRepository;
import org.slf4j.Logger;
import org.springframework.core.io.InputStreamSource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;

import java.io.*;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class SendEmailService implements ISendEmailService {

    private final Logger log;
    private final Keyvault keyvault;
    private final IExecuteProcedure executeProcedure;
    private ConfigurationRepository configurationRepository;
    private SendEmailRepository sendEmailRepository;
    private final JavaMailSender mailSender;

    public SendEmailService(Logger log, Keyvault keyvault, IExecuteProcedure executeProcedure, JavaMailSender mailSender) {
        this.log = log;
        this.keyvault = keyvault;
        this.executeProcedure = executeProcedure;
        this.mailSender = mailSender;
    }

    /**
     * Utility: check if stream is a plain ZIP (not PDF, not Office format).
     */
    private static boolean isZipStream(InputStream inputStream) {
        try {
            inputStream.mark(4);
            byte[] header = new byte[4];
            if (inputStream.read(header) < 4) {
                inputStream.reset();
                return false;
            }
            inputStream.reset();

            // PDF header check
            if (header[0] == 0x25 && header[1] == 0x50 && header[2] == 0x44 && header[3] == 0x46) {
                return false;
            }

            // ZIP magic number check
            if (header[0] != 0x50 || header[1] != 0x4B || header[2] != 0x03 || header[3] != 0x04) {
                return false;
            }

            // Extra check for Office files
            try (ZipInputStream zis = new ZipInputStream(inputStream)) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    String path = entry.getName().toLowerCase();
                    if (path.startsWith("ppt/") || path.startsWith("xl/") || path.startsWith("word/")) {
                        return false;
                    }
                }
            }

            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public CompletableFuture<Void> sendEmail(SendEmailModel sendEmailData, MailBody mailBody, ReportSubscription reportSubscription) {
        return CompletableFuture.runAsync(() -> {
            try {
                String senderEmail = keyvault.getSenderEmail();
                String exportType = reportSubscription.getExportFormat();

                String fileName;
                InputStream exportStream = new ByteArrayInputStream(mailBody.getExportStream().toByteArray());

                if (isZipStream(exportStream)) {
                    fileName = mailBody.getReportName() + ".zip";
                } else {
                    if (mailBody.getPageName() == null || mailBody.getPageName().isEmpty()) {
                        fileName = mailBody.getReportName() + "." + exportType;
                    } else {
                        fileName = mailBody.getReportName() + "_" + mailBody.getPageName() + "." + exportType;
                    }
                }

                // reset stream again for later use (e.g., attachment)
                exportStream.reset();


                mailBody.getExportStream().reset();

                ConcurrentLinkedQueue<MessageModel> messages = new ConcurrentLinkedQueue<>();

                // Create attachment
                InputStreamSource attachment =
                        new InputStreamResource(new ByteArrayInputStream(mailBody.getExportStream().toByteArray()));

                List<String> recipients = sendEmailData.getMailId();
                for (String receiverEmail : recipients) {
                    jakarta.mail.internet.MimeMessage mimeMessage = mailSender.createMimeMessage();
                    MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

                    helper.setFrom(senderEmail);
                    helper.setTo(receiverEmail);
                    helper.setSubject(sendEmailData.getSubject());

                    // Load HTML template
                    File templateFile = new File(EmailConstants.DIRECTORY_BASE_PATH + "/Constants/EmailTemplate.htm");
                    String htmlBody = new String(java.nio.file.Files.readAllBytes(templateFile.toPath()));

                    // Replace placeholders
                    htmlBody = htmlBody.replace("$BrandName", mailBody.getBrandName());
                    htmlBody = htmlBody.replace("$ReportName", mailBody.getReportName());
                    htmlBody = htmlBody.replace("$ButtonLink", sendEmailData.isHasAttachment() ? "Go to Report" : "Download Report");
                    htmlBody = htmlBody.replace("$Link", mailBody.getUrl());
                    htmlBody = htmlBody.replace("$OptionalMessage", mailBody.getContent());
                    htmlBody = htmlBody.replace("$Optional", (mailBody.getContent() == null || mailBody.getContent().isEmpty()) ? "" : "Optional Message:");
                    htmlBody = htmlBody.replace("$VisualAttachmentMessage", "");
                    htmlBody = htmlBody.replace("$PageName", (mailBody.getPageName() == null || mailBody.getPageName().isEmpty()) ? mailBody.getReportName() : mailBody.getPageName());

                    helper.setText(htmlBody, true);

                    if (sendEmailData.isHasAttachment()) {
                        helper.addAttachment(fileName, attachment);
                    }

                    MessageModel messageModel = new MessageModel();
                    messageModel.setMailMessage(mimeMessage);
                    messageModel.setCreateByUserEmailId(sendEmailData.getCreatedByUserId().toString());

                    messages.add(messageModel);
                }

                // Init repositories
                configurationRepository = new ConfigurationRepository(executeProcedure);
                sendEmailRepository = new SendEmailRepository(log,  configurationRepository,keyvault, mailSender);

                // Send all emails
                sendEmailRepository.sendEmail(messages);

            } catch (Exception e) {
                log.error("Failed to send email", e);
                throw new RuntimeException("Failed to send email", e);
            }
        });
    }
}
