package com.forumhub.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TopicRequestDTO(
        @NotBlank(message = "O título não pode estar em branco")
        @Size(min = 5, max = 100, message = "O título deve ter entre 5 e 100 caracteres")
        String title,

        @NotBlank(message = "A mensagem não pode estar em branco")
        @Size(min = 10, max = 1000, message = "A mensagem deve ter entre 10 e 1000 caracteres")


        String message
)

{}