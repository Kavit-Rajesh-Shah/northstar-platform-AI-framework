package com.arch.northstar.ai.observability.model;

import com.arch.northstar.ai.core.model.AiModelInfo;
import com.arch.northstar.ai.core.usage.TokenUsage;
import com.arch.northstar.ai.context.AiExecutionContext;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

/**
 * Canonical observability event for an AI operation.
 */
public record AiObservation(

        String operationName,
        String promptHash,

        AiExecutionContext context,
        AiModelInfo modelInfo,

        TokenUsage tokenUsage,
        AiCostEstimate costEstimate,

        AiObservationStatus status,
        String errorMessage,

        Instant startTime,
        Instant endTime,

        Map<String, Object> attributes
) {

    public Duration duration() {
        if (startTime == null || endTime == null) {
            return Duration.ZERO;
        }
        return Duration.between(startTime, endTime);
    }
}