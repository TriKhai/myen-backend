package com.tken.myen.dto.topic;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateTopicRequest {
    @NotBlank(message = "Name is required")
    private String name;

    private String description;

    @NotNull(message = "isPublic is required")
    private Boolean isPublic;

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Boolean getIsPublic() { return isPublic; }
}
