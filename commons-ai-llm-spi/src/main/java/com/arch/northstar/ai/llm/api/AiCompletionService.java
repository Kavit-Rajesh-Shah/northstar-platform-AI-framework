package com.arch.northstar.ai.llm.api;

import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiResponse;

/**
 * Platform-level service for text completion use cases.
 */
public interface AiCompletionService {

    AiResponse<String> complete(AiPrompt prompt);
}