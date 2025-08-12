package com.forumhub.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "topic")
@NoArgsConstructor
@AllArgsConstructor
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O título não pode estar em branco")
    @Size(min = 5, max = 100, message = "O título deve ter entre 5 e 100 caracteres")
    private String title;

    @NotBlank(message = "A mensagem não pode estar em branco")
    @Size(min = 10, max = 1000, message = "A mensagem deve ter entre 10 e 1000 caracteres")
    private String message;

    @NotNull
    private LocalDateTime creationDate = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @NotNull
    private TopicStatus status = TopicStatus.NOT_ANSWERED;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User author;

    @OneToMany(mappedBy = "topic", cascade = CascadeType.ALL)
    private List<Answer> answers;

    public enum TopicStatus {
        NOT_ANSWERED,
        NOT_SOLVED,

        SOLVED,
        CLOSED
    }
}