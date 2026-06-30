package com.tken.myen.mapper;

import com.tken.myen.dto.topic.CreateTopicRequest;
import com.tken.myen.dto.topic.TopicResponse;
import com.tken.myen.entity.Topic;

public class TopicMapper {

    public static TopicResponse toResponse(Topic topic) {
        TopicResponse dto = new TopicResponse();
        dto.setName(topic.getName());
        dto.setDescription(topic.getDescription());
        dto.setIsPublic(topic.getIsPublic());
        dto.setCreatedAt(topic.getCreatedAt());

        return dto;
    }
    
    public static Topic toEntity(CreateTopicRequest request) {

        Topic topic = new Topic();

        topic.setName(request.getName());
        topic.setDescription(request.getDescription());
        topic.setIsPublic(request.getIsPublic());

        return topic;
    }
}
