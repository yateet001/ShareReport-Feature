package com.company.embed.EmailService.Model;

import jakarta.mail.internet.MimeMessage;

/**
 * Class for storing details about a message.
 */
public class MessageModel {

    /**
     * A public property of type MimeMessage.
     */
    private MimeMessage mailMessage;

    /**
     * Email ID of the user who created the message.
     */
    private String createByUserEmailId;

    /**
     * Send status: 1 = first trial, 2 = second trial, after that mail sent to creator in case of failure.
     */
    private int sendStatus;

    // Getters and Setters
    public MimeMessage getMailMessage() {
        return mailMessage;
    }

    public void setMailMessage(MimeMessage mailMessage) {
        this.mailMessage = mailMessage;
    }

    public String getCreateByUserEmailId() {
        return createByUserEmailId;
    }

    public void setCreateByUserEmailId(String createByUserEmailId) {
        this.createByUserEmailId = createByUserEmailId;
    }

    public int getSendStatus() {
        return sendStatus;
    }

    public void setSendStatus(int sendStatus) {
        this.sendStatus = sendStatus;
    }
}