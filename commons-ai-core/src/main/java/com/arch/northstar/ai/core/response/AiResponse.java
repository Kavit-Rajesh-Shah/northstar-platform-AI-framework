package com.arch.northstar.ai.core.response;

import com.arch.northstar.ai.core.metadata.AiMetadata;
import com.arch.northstar.ai.core.model.AiModelInfo;
import com.arch.northstar.ai.core.usage.TokenUsage;

/**
 * Normalized AI response wrapper.
 */
public record AiResponse<T>(
        T result,
        TokenUsage tokenUsage,
        AiModelInfo modelInfo,
        AiFinishReason finishReason,
        AiMetadata metadata
) {
}
