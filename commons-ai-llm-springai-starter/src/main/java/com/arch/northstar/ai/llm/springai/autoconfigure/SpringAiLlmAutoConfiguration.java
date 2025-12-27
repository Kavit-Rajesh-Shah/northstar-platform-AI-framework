package com.arch.northstar.ai.llm.springai.autoconfigure;

import com.arch.northstar.ai.llm.provider.AiChatProvider;
import com.arch.northstar.ai.llm.springai.provider.SpringAiChatProvider;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(ChatModel.class)
public class SpringAiLlmAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(AiChatProvider.class)
    public AiChatProvider springAiChatProvider(
            ChatModel chatModel,
            AiObservationPublisher observationPublisher) {

        return new SpringAiChatProvider(chatModel, observationPublisher);
    }
}
