package com.tken.myen.dto.topic;

public class TopicRequest {
    private String name;
    private String description;
    private Boolean isPublic;

    public TopicRequest(){}

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Boolean getIsPublic() { return isPublic; }

    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
    
}
