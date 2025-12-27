package com.arch.northstar.ai.llm.api;

import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiResponse;

/**
 * Platform-level service for AI chat interactions.
 */
public interface AiChatService {

    AiResponse<String> chat(String prompt);

    AiResponse<String> chat(AiPrompt prompt);
}
