package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.SendEmailModel;
import com.company.embed.EmailService.Model.MailBody;
import com.company.embed.EmailService.Model.ReportSubscription;

import java.util.concurrent.CompletableFuture;

public interface ISendEmailService {

    CompletableFuture<Void> sendEmail(SendEmailModel sendEmailData, MailBody mailBody, ReportSubscription reportSubscription);

}
