package com.forumhub.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "ForumHub API está rodando! Acesse:"
                + "<br><a href='/h2-console'>H2 Console</a>"
                + "<br><a href='/swagger-ui.html'>Swagger UI</a>";
    }
}