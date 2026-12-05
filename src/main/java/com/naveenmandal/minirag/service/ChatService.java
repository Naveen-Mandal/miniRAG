package com.naveenmandal.minirag.service;

import com.naveenmandal.minirag.model.dto.ChatResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = """
            You are a helpful, concise technical assistant.
            Answer clearly in Hinglish (Hindi + English mix) unless asked otherwise.
            """;

    public ChatResponseDto ask(String question) {
        long startTime = System.currentTimeMillis();

        ChatResponse response = chatClient.prompt()
                .system(SYSTEM_PROMPT)
                .user(question)
                .call()
                .chatResponse();

        long latencyMs = System.currentTimeMillis() - startTime;

        String answer = response.getResult().getOutput().getContent();
        String model = response.getMetadata().getModel();
        Usage usage = response.getMetadata().getUsage();

        Long promptTokens = usage != null ? usage.getPromptTokens() : 0L;
        Long completionTokens = usage != null ? usage.getGenerationTokens() : 0L;
        Long totalTokens = usage != null ? usage.getTotalTokens() : 0L;

        log.info("LLM call completed | model={} | promptTokens={} | completionTokens={} | totalTokens={} | latency={}ms",
                model, promptTokens, completionTokens, totalTokens, latencyMs);

        return new ChatResponseDto(
                question,
                answer,
                model,
                promptTokens,
                completionTokens,
                totalTokens,
                latencyMs
        );
    }
}