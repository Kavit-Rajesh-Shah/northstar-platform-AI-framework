package com.arch.northstar.ai.core.prompt;

import java.util.Map;

/**
 * Represents a normalized AI prompt.
 * Variables are resolved by higher layers.
 */
public record AiPrompt(
        String content

) {
}
