package com.arch.northstar.ai.core.model;

/**
 * Identifies the AI model used for execution.
 */
public record AiModelInfo(
        String provider,
        String modelName,
        String modelVersion
) {
}