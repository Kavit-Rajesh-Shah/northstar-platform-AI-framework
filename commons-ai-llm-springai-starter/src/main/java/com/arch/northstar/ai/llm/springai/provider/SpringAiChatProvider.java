package com.arch.northstar.ai.llm.springai.provider;

import com.arch.northstar.ai.context.AiExecutionContext;
import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiResponse;
import com.arch.northstar.ai.llm.options.AiChatOptions;
import com.arch.northstar.ai.llm.provider.AiChatProvider;
import com.arch.northstar.ai.llm.springai.mapper.SpringAiResponseMapper;
import com.arch.northstar.ai.llm.springai.exception.SpringAiExceptionTranslator;
import com.arch.northstar.ai.observability.lifecycle.AiObservationScope;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class SpringAiChatProvider implements AiChatProvider {

    private final ChatModel chatModel;
    private final AiObservationPublisher observationPublisher;

    public SpringAiChatProvider(
            ChatModel chatModel,
            AiObservationPublisher observationPublisher) {

        this.chatModel = chatModel;
        this.observationPublisher = observationPublisher;
    }

    @Override
    public boolean isAvailable() {
        return chatModel != null;
    }

    @Override
    public AiResponse<String> chat(
            AiPrompt prompt,
            AiExecutionContext context,
            AiChatOptions options) {

        try (AiObservationScope scope =
                     AiObservationScope.start(observationPublisher, obs -> {})) {

            var extraOptions = OpenAiChatOptions.builder()
                    .model(chatModel.getDefaultOptions().getModel())
                    .build(); // Ensure NO .withExtraBody() is called here
            Prompt springPrompt = new Prompt(prompt.content(),extraOptions);
            ChatResponse response = chatModel.call(springPrompt);

            AiResponse<String> aiResponse =
                    SpringAiResponseMapper.map(response);

            scope.success(SpringAiResponseMapper.toObservation(
                    prompt, context, aiResponse));

            return aiResponse;

        } catch (Exception ex) {
            throw SpringAiExceptionTranslator.translate(ex);
        }
    }
}
