package com.arch.northstar.ai.llm.options;

import java.util.Map;

/**
 * Optional runtime options for LLM chat invocations.
 */
public record AiChatOptions(
        Double temperature,
        Integer maxTokens,
        Map<String, Object> attributes
) {

    public AiChatOptions {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }

    public static AiChatOptions defaults() {
        return new AiChatOptions(null, null, Map.of());
    }
}
