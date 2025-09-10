package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.MessageModel;
import java.util.Queue;
import java.util.concurrent.CompletableFuture;

public interface ISendEmailRepository {

    /**
     * Sends emails from the provided queue of MessageModel objects.
     *
     * @param messages Queue of messages to be sent
     * @return CompletableFuture representing the asynchronous operation
     */
    CompletableFuture<Void> sendEmail(Queue<MessageModel> messages);
}
