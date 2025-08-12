package com.forumhub.service;

import com.forumhub.dto.TopicRequestDTO;
import com.forumhub.dto.TopicResponseDTO;
import com.forumhub.exception.NotFoundException;
import com.forumhub.model.Topic;
import com.forumhub.model.User;
import com.forumhub.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TopicService {

    @Autowired
    private TopicRepository topicRepository;

    @Autowired
    private UserService userService;

    @Transactional(readOnly = true)
    public List<TopicResponseDTO> findAll() {
        return topicRepository.findAll().stream()
                .map(TopicResponseDTO::new)
                .toList();
    }

    @Transactional(readOnly = true)
    public TopicResponseDTO findById(Long id) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tópico não encontrado"));
        return new TopicResponseDTO(topic);
    }

    @Transactional
    public TopicResponseDTO create(TopicRequestDTO dto) {
        User author = userService.getAuthenticatedUser();
        Topic topic = new Topic();
        topic.setTitle(dto.title());
        topic.setMessage(dto.message());
        topic.setAuthor(author);
        topic = topicRepository.save(topic);
        return new TopicResponseDTO(topic);
    }

    @Transactional
    public TopicResponseDTO update(Long id, TopicRequestDTO dto) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tópico não encontrado"));

        // Verifica se o usuário é o autor do tópico
        User author = userService.getAuthenticatedUser();
        if (!topic.getAuthor().getId().equals(author.getId())) {
            throw new SecurityException("Você não tem permissão para editar este tópico");
        }

        topic.setTitle(dto.title());
        topic.setMessage(dto.message());
        topic = topicRepository.save(topic);
        return new TopicResponseDTO(topic);
    }

    @Transactional
    public void delete(Long id) {
        Topic topic = topicRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Tópico não encontrado"));

        // Verifica se o usuário é o autor do tópico
        User author = userService.getAuthenticatedUser();
        if (!topic.getAuthor().getId().equals(author.getId())) {
            throw new SecurityException("Você não tem permissão para excluir este tópico");
        }

        topicRepository.delete(topic);
    }
}