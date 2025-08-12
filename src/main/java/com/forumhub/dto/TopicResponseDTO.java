package com.forumhub.dto;

import com.forumhub.model.Topic;

import java.time.LocalDateTime;

public record TopicResponseDTO(
        Long id,
        String title,
        String message,
        LocalDateTime creationDate,
        Topic.TopicStatus status,
        Long authorId,
        String authorName
) {
    public TopicResponseDTO(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreationDate(),
                topic.getStatus(),
                topic.getAuthor().getId(),
                topic.getAuthor().getName()
        );
    }
}