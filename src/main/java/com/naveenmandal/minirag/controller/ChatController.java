package com.naveenmandal.minirag.controller;

import com.naveenmandal.minirag.model.dto.ChatResponseDto;
import com.naveenmandal.minirag.service.ChatService;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @GetMapping
    public ChatResponseDto chat(
            @RequestParam("q") @NotBlank(message = "Question 'q' must not be blank") String question) {
        return chatService.ask(question);
    }
}