package com.arch.northstar.ai.llm.springai.mapper;

import com.arch.northstar.ai.context.AiExecutionContext;
import com.arch.northstar.ai.core.metadata.AiMetadata;
import com.arch.northstar.ai.core.model.AiModelInfo;
import com.arch.northstar.ai.core.prompt.AiPrompt;
import com.arch.northstar.ai.core.response.AiFinishReason;
import com.arch.northstar.ai.core.response.AiResponse;
import com.arch.northstar.ai.core.usage.TokenUsage;
import com.arch.northstar.ai.observability.model.AiObservation;

import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.model.ChatResponse;

import java.time.Instant;
import java.util.Map;

public final class SpringAiResponseMapper {

    private SpringAiResponseMapper() {
    }

    public static AiResponse<String> map(ChatResponse response) {

        var result = response.getResult().getOutput().getText();
        var metaData = response.getMetadata();
        var usage = metaData.getUsage();

        TokenUsage tokenUsage = new TokenUsage(
                usage.getPromptTokens(),
                usage.getCompletionTokens(),
                usage.getTotalTokens()
        );

        AiModelInfo modelInfo = new AiModelInfo(
                "NorthStar-Supported-llm", // this is hardcoded now since we don't have mechanism to get provider information from chatReponseMetaData
                metaData.getModel(),
                metaData.getModel()
        );

        return new AiResponse<>(
                result,
                tokenUsage,
                modelInfo,
                AiFinishReason.COMPLETED,
                new AiMetadata(Map.of())
        );
    }

    public static AiObservation toObservation(
            AiPrompt prompt,
            AiExecutionContext context,
            AiResponse<String> response) {

        return new AiObservation(
                "ai.chat",
                Integer.toHexString(prompt.content().hashCode()),
                context,
                response.modelInfo(),
                response.tokenUsage(),
                null,
                null,
                null,
                Instant.now(),
                Instant.now(),
                Map.of()
        );
    }
}