package com.arch.northstar.ai.llm.provider;

import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiResponse;
import com.arch.northstar.ai.context.AiExecutionContext;
import com.arch.northstar.ai.llm.options.AiChatOptions;

/**
 * Provider SPI for AI chat interactions.
 *
 * Implementations hide concrete LLM clients (Spring AI, SDKs).
 */
public interface AiChatProvider {

    /**
     * @return true if this provider supports the current runtime environment
     */
    boolean isAvailable();

    /**
     * Execute a chat request.
     */
    AiResponse<String> chat(
            AiPrompt prompt,
            AiExecutionContext context,
            AiChatOptions options
    );
}
