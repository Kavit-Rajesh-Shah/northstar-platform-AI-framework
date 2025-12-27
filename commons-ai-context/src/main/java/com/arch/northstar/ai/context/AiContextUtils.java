package com.arch.northstar.ai.context;

/**
 * Convenience utilities for AI context usage.
 */
public final class AiContextUtils {

    private AiContextUtils() {
    }

    public static String requireTenantId() {
        return requireContext().tenantId();
    }

    public static String requireUserId() {
        return requireContext().userId();
    }

    public static String requireUseCase() {
        return requireContext().useCase();
    }

    private static AiExecutionContext requireContext() {
        AiExecutionContext ctx = AiContextHolder.get();
        if (ctx == null) {
            throw new IllegalStateException("No AiExecutionContext available");
        }
        return ctx;
    }
}
