package com.arch.northstar.ai.autoconfigure.service;

import com.arch.northstar.ai.context.AiContextHolder;
import com.arch.northstar.ai.context.AiExecutionContext;
import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiResponse;
import com.arch.northstar.ai.llm.api.AiChatService;
import com.arch.northstar.ai.llm.exception.AiProviderUnavailableException;
import com.arch.northstar.ai.llm.options.AiChatOptions;
import com.arch.northstar.ai.llm.provider.AiChatProvider;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;

import java.util.List;

public class DefaultAiChatService implements AiChatService {

    private final AiChatProvider provider;
    private final AiObservationPublisher observationPublisher;

    public DefaultAiChatService(
            List<AiChatProvider> providers,
            AiObservationPublisher observationPublisher) {

        this.provider = providers.stream()
                .filter(AiChatProvider::isAvailable)
                .findFirst()
                .orElseThrow(() ->
                        new AiProviderUnavailableException("No AI chat provider available"));

        this.observationPublisher = observationPublisher;
    }

    @Override
    public AiResponse<String> chat(String prompt) {
        return chat(new AiPrompt(prompt));
    }

    @Override
    public AiResponse<String> chat(AiPrompt prompt) {
        AiExecutionContext context = AiContextHolder.get();

        if (context == null) {
            throw new IllegalStateException("AiExecutionContext is not set");
        }

        return provider.chat(prompt, context, AiChatOptions.defaults());
    }
}