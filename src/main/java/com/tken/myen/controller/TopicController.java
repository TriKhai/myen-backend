package com.tken.myen.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tken.myen.dto.ApiResponse;
import com.tken.myen.dto.topic.CreateTopicRequest;
import com.tken.myen.dto.topic.TopicResponse;
import com.tken.myen.service.TopicService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/topics")
@RequiredArgsConstructor
public class TopicController {
    private final TopicService topicService;

    @PostMapping()
    public ResponseEntity<ApiResponse<TopicResponse>> create(
            @RequestParam UUID userId,
            @RequestBody CreateTopicRequest request
    ) {
        TopicResponse topicResponse = topicService.createTopic(userId, request);

        return ResponseEntity.ok(
            ApiResponse.<TopicResponse>builder()
                .message("Topic created successfully")
                .data(topicResponse)
                .build()
        );
    }

}
