package com.naveenmandal.minirag.model.dto;

public record ChatResponseDto(
        String question,
        String answer,
        String model,
        Long promptTokens,
        Long completionTokens,
        Long totalTokens,
        long latencyMs
) {
}