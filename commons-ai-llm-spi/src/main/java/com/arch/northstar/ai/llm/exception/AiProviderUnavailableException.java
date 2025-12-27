package com.arch.northstar.ai.llm.exception;

/**
 * Thrown when no LLM provider is available at runtime.
 */
public class AiProviderUnavailableException extends RuntimeException {

    public AiProviderUnavailableException(String message) {
        super(message);
    }
}
