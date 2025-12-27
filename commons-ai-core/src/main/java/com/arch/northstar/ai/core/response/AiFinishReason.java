package com.arch.northstar.ai.core.response;

/**
 * Indicates how an AI response was completed.
 */
public enum AiFinishReason {
    COMPLETED,
    STOP_SEQUENCE,
    TOKEN_LIMIT,
    FILTERED,
    ERROR
}
