package com.arch.northstar.ai.context;

import java.util.Optional;

/**
 * Safe accessor for AI execution context.
 */
public final class AiContextAccessor {

    private AiContextAccessor() {
    }

    public static Optional<AiExecutionContext> currentContext() {
        return Optional.ofNullable(AiContextHolder.get());
    }

    public static boolean isPresent() {
        return currentContext().isPresent();
    }
}