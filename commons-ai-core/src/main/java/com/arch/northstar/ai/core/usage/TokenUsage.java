package com.arch.northstar.ai.core.usage;

/**
 * Token usage metadata for an AI invocation.
 */
public record TokenUsage(
        int promptTokens,
        int completionTokens,
        int totalTokens
) {
}
