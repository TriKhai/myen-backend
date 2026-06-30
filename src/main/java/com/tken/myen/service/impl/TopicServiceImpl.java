package com.tken.myen.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.tken.myen.dto.topic.CreateTopicRequest;
import com.tken.myen.dto.topic.TopicResponse;
import com.tken.myen.dto.topic.UpdateTopicRequest;
import com.tken.myen.entity.Topic;
import com.tken.myen.entity.User;
import com.tken.myen.exception.ResourceNotFoundException;
import com.tken.myen.mapper.TopicMapper;
import com.tken.myen.repository.TopicRepository;
import com.tken.myen.repository.UserRepository;
import com.tken.myen.service.TopicService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TopicServiceImpl implements TopicService{

    private final TopicRepository topicRepository;
    private final UserRepository userRepository;


    @Override
    public TopicResponse createTopic(UUID userId, CreateTopicRequest request) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Topic topic = TopicMapper.toEntity(request);

        topic.setUser(user);
        topic.setCreatedAt(LocalDateTime.now());

        Topic savedTopic = topicRepository.save(topic);

        return TopicMapper.toResponse(savedTopic);
    }

    @Override
    public TopicResponse getById(UUID id) {
        Topic topic = topicRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Topic not found"));
        return TopicMapper.toResponse(topic);
    }

    @Override
    public List<TopicResponse> getByUser(UUID userId) {
        return topicRepository.findByUserId(userId)
                .stream()
                .map(TopicMapper::toResponse)
                .toList();
    }

    @Override
    public TopicResponse update(UUID id, UpdateTopicRequest request) {
        Topic topic = topicRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Topic not found"));
        
        topic.setName(request.getName());
        topic.setDescription(request.getDescription());
        topic.setIsPublic(request.getIsPublic());
        
        topicRepository.save(topic);
        return TopicMapper.toResponse(topic);
    }

    @Override
    public void delete(UUID id) {
        topicRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Topic not found"));
        topicRepository.deleteById(id);
    }
    
}
