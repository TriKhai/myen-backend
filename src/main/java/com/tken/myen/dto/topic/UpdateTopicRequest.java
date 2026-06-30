package com.tken.myen.dto.topic;

public class UpdateTopicRequest {
    private String name;
    private String description;
    private Boolean isPublic;


    public String getName() { return name; }
    public String getDescription() { return description; }
    public Boolean getIsPublic() { return isPublic; }
}
