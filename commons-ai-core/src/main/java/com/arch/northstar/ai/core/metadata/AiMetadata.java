package com.arch.northstar.ai.core.metadata;

import java.util.Map;

/**
 * Arbitrary metadata attached to AI responses.
 */
public record AiMetadata(
        Map<String, Object> attributes
) {

    public AiMetadata {
        attributes = attributes == null ? Map.of() : Map.copyOf(attributes);
    }
}
