package com.visa.Embed.Model;

public class SubscriptionUser extends User {

    public SubscriptionUser() {
        super();
    }

    public SubscriptionUser(String identifier,
                            PrincipalType principalType,
                            String emailAddress,
                            String displayName,
                            String graphId,
                            String userType,
                            ServicePrincipalProfile profile) {
        super(identifier, principalType, emailAddress, displayName, graphId, userType, profile);
    }

    @Override
    public void validate() {
        super.validate();
    }
}
