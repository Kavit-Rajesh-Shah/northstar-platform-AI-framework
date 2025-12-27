package com.arch.northstar.ai.llm.springai.exception;

import com.arch.northstar.ai.core.error.AiErrorCode;
import com.arch.northstar.ai.core.error.AiException;

public final class SpringAiExceptionTranslator {

    private SpringAiExceptionTranslator() {
    }

    public static RuntimeException translate(Exception ex) {

        // Future: map specific Spring AI exceptions
        return new AiException(
                AiErrorCode.PROVIDER_ERROR,
                "Spring AI provider error",
                ex
        );
    }
}
