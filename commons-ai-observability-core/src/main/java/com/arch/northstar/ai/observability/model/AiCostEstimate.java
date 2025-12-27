package com.arch.northstar.ai.observability.model;

import java.math.BigDecimal;

/**
 * Estimated monetary cost of an AI invocation.
 */
public record AiCostEstimate(
        String currency,
        BigDecimal amount
) {
}