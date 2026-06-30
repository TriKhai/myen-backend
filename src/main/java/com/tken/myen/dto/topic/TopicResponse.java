package com.tken.myen.dto.topic;

import java.time.LocalDateTime;
import java.util.UUID;

public class TopicResponse {
    private UUID id;
    private String name;
    private String description;
    private Boolean isPublic;
    private LocalDateTime createdAt;

    public TopicResponse() {}

    public TopicResponse(UUID id, String name, String description, Boolean isPublic, LocalDateTime createdAt) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.isPublic = isPublic;
        this.createdAt = createdAt;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Boolean getIsPublic() { return isPublic; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void setId(UUID id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setIsPublic(Boolean isPublic) { this.isPublic = isPublic; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
