package com.company.embed.EmailService.Repository;

import com.company.embed.EmailService.Constants.SQLConstants;
import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Interface.IBrandDetailRepository;
import com.company.embed.EmailService.Model.BrandDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.sql.ResultSet;
import java.sql.SQLException;


import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Repository
public class BrandDetailRepository implements IBrandDetailRepository {

    private final IExecuteProcedure executeProcedure;

    @Autowired
    public BrandDetailRepository(IExecuteProcedure executeProcedure) {
        this.executeProcedure = executeProcedure;
    }

    @Override
    public CompletableFuture<BrandDetail> getBrandDetails() {
        return CompletableFuture.supplyAsync(() -> {
            try (ResultSet rs = executeProcedure.executeReadProcedure(
                    Map.of("@StatementType", SQLConstants.SELECT),
                    SQLConstants.BRANDING_SP
            ).join()) {  // <-- block until CompletableFuture completes
                if (rs != null && rs.next()) {
                    BrandDetail brandDetail = new BrandDetail();
                    brandDetail.setBrandName(rs.getString("BrandName"));
                    String logoUrl = rs.getString("LogoUrl");
                    brandDetail.setLogoUrl(logoUrl != null && !logoUrl.isBlank() ? logoUrl : null);
                    brandDetail.setImageExtension(rs.getString("ImageExtension"));
                    return brandDetail;
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            return null;
        });
    }

}
