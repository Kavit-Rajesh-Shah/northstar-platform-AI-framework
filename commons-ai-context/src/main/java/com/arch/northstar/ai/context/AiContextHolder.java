package com.arch.northstar.ai.context;

/**
 * Thread-bound holder for AiExecutionContext.
 */
public final class AiContextHolder {

    private static final ThreadLocal<AiExecutionContext> CONTEXT =
            new ThreadLocal<>();

    private AiContextHolder() {
    }

    public static void set(AiExecutionContext context) {
        CONTEXT.set(context);
    }

    public static AiExecutionContext get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}