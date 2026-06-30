package com.tken.myen.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tken.myen.entity.Topic;

@Repository
public interface TopicRepository extends JpaRepository<Topic, UUID> {
    List<Topic> findByUserId(UUID userId);
    List<Topic> findByIsPublicTrue();
    // Page<Topic> findByUserIdAndIsPublic(UUID userId, Boolean isPublic, Pageable pageable);
}
