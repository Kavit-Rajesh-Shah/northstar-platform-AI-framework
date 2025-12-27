package com.arch.northstar.ai.autoconfigure;

import com.arch.northstar.ai.llm.api.AiChatService;
import com.arch.northstar.ai.llm.provider.AiChatProvider;
import com.arch.northstar.ai.observability.noop.NoOpAiObservationPublisher;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;
import com.arch.northstar.ai.autoconfigure.service.DefaultAiChatService;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

import java.util.List;

@AutoConfiguration
@ConditionalOnClass(AiChatService.class)
public class AiAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public AiObservationPublisher aiObservationPublisher() {
        return new NoOpAiObservationPublisher();
    }

    @Bean
    @ConditionalOnMissingBean
    public AiChatService aiChatService(
            List<AiChatProvider> providers,
            AiObservationPublisher observationPublisher) {

        return new DefaultAiChatService(providers, observationPublisher);
    }
}