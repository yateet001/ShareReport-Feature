package com.visa.Embed.Model;

import java.util.*;

/**
 * Class for representing the group details of user.
 */
public class UserGroupDetails {
    private UUID groupId;
    private String displayName;
    private String description;

    public UUID getGroupId() {
        return groupId;
    }
    public void setGroupId(UUID groupId) {
        this.groupId = groupId;
    }

    public String getDisplayName() {
        return displayName;
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}