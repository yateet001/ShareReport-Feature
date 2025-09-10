package com.company.embed.EmailService.Interface;

import com.company.embed.EmailService.Model.BrandDetail;
import java.util.concurrent.CompletableFuture;

public interface IBrandDetailRepository {
    
    /**
     * Method to get branding details asynchronously.
     * 
     * @return CompletableFuture containing BrandDetail or null
     */
    CompletableFuture<BrandDetail> getBrandDetails();
}
