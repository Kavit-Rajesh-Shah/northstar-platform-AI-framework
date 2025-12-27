package com.arch.northstar.ai.context;

import java.util.Map;
import java.util.Objects;

/**
 * Execution context for an AI operation.
 * Immutable and safe to propagate across layers.
 */
public final class AiExecutionContext {

    private final String tenantId;
    private final String userId;
    private final String useCase;
    private final String correlationId;
    private final Map<String, Object> attributes;

    private AiExecutionContext(Builder builder) {
        this.tenantId = builder.tenantId;
        this.userId = builder.userId;
        this.useCase = builder.useCase;
        this.correlationId = builder.correlationId;
        this.attributes = builder.attributes == null
                ? Map.of()
                : Map.copyOf(builder.attributes);
    }

    public String tenantId() {
        return tenantId;
    }

    public String userId() {
        return userId;
    }

    public String useCase() {
        return useCase;
    }

    public String correlationId() {
        return correlationId;
    }

    public Map<String, Object> attributes() {
        return attributes;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String tenantId;
        private String userId;
        private String useCase;
        private String correlationId;
        private Map<String, Object> attributes;

        public Builder tenantId(String tenantId) {
            this.tenantId = tenantId;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder useCase(String useCase) {
            this.useCase = useCase;
            return this;
        }

        public Builder correlationId(String correlationId) {
            this.correlationId = correlationId;
            return this;
        }

        public Builder attributes(Map<String, Object> attributes) {
            this.attributes = attributes;
            return this;
        }

        public AiExecutionContext build() {
            Objects.requireNonNull(tenantId, "tenantId must not be null");
            Objects.requireNonNull(useCase, "useCase must not be null");
            return new AiExecutionContext(this);
        }
    }
}
