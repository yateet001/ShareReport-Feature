package com.visa.Embed.Interface;

import com.visa.Embed.Model.BrandingModel;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for defining the functionality for branding details repository.
 */
public interface IBrandingDetailRepository {

    /**
     * Method to get branding model asynchronously.
     *
     * @return CompletableFuture of BrandingModel (can be null)
     */
    CompletableFuture<BrandingModel> getBrandingModel();
}
