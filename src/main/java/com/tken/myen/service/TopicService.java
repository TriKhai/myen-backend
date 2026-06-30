package com.tken.myen.service;

import java.util.List;
import java.util.UUID;

import com.tken.myen.dto.topic.CreateTopicRequest;
import com.tken.myen.dto.topic.TopicResponse;
import com.tken.myen.dto.topic.UpdateTopicRequest;

public interface TopicService {
    TopicResponse createTopic(UUID userId, CreateTopicRequest request);
    TopicResponse getById(UUID id);
    List<TopicResponse> getByUser(UUID userId);
    TopicResponse update(UUID id, UpdateTopicRequest request);
    void delete(UUID id);
}
