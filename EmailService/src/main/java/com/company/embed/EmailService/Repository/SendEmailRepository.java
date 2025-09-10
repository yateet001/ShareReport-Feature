package com.company.embed.EmailService.Repository;

import com.company.embed.EmailService.Interface.IConfigurationRepository;
import com.company.embed.EmailService.Interface.ISendEmailRepository;
import com.company.embed.EmailService.Model.ConfigurationModel;
import com.company.embed.EmailService.Model.MessageModel;
import com.company.embed.EmailService.Service.Keyvault;
import com.company.embed.EmailService.Constants.MessageConstants;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Repository;

import jakarta.mail.internet.MimeMessage;

import java.util.Arrays;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;

@Repository
public class SendEmailRepository implements ISendEmailRepository {

    private final Logger log;
    private final Keyvault keyvault;
    private final IConfigurationRepository configurationRepository;
    private final JavaMailSender mailSender;

    @Autowired
    public SendEmailRepository(Logger log,
                               IConfigurationRepository configurationRepository,
                               Keyvault keyvault,
                               JavaMailSender mailSender) {
        this.log = log;
        this.configurationRepository = configurationRepository;
        this.keyvault = keyvault;
        this.mailSender = mailSender;
    }

    @Override
    public CompletableFuture<Void> sendEmail(Queue<MessageModel> messages) {
        return configurationRepository.getConfigurationData()
                .thenAcceptAsync(configData -> {
                    // Fetch SMTP config
                    String emailPortData = configData.stream()
                            .filter(c -> "Port".equals(c.getConfigurationType()))
                            .findFirst()
                            .map(ConfigurationModel::getConfigurationValue)
                            .orElse("587");

                    String emailSMTPHostData = configData.stream()
                            .filter(c -> "SMTPHost".equals(c.getConfigurationType()))
                            .findFirst()
                            .map(ConfigurationModel::getConfigurationValue)
                            .orElse("smtp.example.com");

                    // Process queue
                    while (!messages.isEmpty()) {
                        MessageModel emailMessage = messages.poll();
                        if (emailMessage != null) {
                            try {
                                MimeMessage mimeMessage = mailSender.createMimeMessage();
                                MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
                                helper.setTo(emailMessage.getCreateByUserEmailId());
                                helper.setSubject(emailMessage.getMailMessage().getSubject());
                                Object content = emailMessage.getMailMessage().getContent();
                                String body = content instanceof String ? (String) content : "";
                                helper.setText(body, true);

                               // helper.setText(emailMessage.getMailMessage().getBody(), true); // HTML

                                mailSender.send(mimeMessage);

                                log.info("{} {} with subject: {} [{}]",
                                        MessageConstants.MAIL_SENT,
                                        Arrays.toString(emailMessage.getMailMessage().getAllRecipients()),
                                        emailMessage.getMailMessage().getSubject(),
                                        java.time.Instant.now());

                            } catch (Exception ex) {
                                if (emailMessage.getSendStatus() < 2) {
                                    emailMessage.setSendStatus(emailMessage.getSendStatus() + 1);
                                    messages.add(emailMessage); // retry
                                } else {
                                	try {
                                        log.error("{} to {} with subject: {}",
                                                MessageConstants.MAIL_SEND_FAILED,
                                                Arrays.toString(emailMessage.getMailMessage().getAllRecipients()),
                                                emailMessage.getMailMessage().getSubject(),
                                                ex);
                                    } catch (Exception logEx) {
                                        log.error("Error logging failed email: {}", logEx.getMessage());
                                    }
                                }
                            }
                        }
                    }
                });
    }
}
