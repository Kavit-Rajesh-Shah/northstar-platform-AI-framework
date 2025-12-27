# Northstar AI Platform

## Overview

The **Northstar AI Platform** is a foundational, enterprise-grade AI enablement layer designed to provide **governed, observable, and provider-agnostic AI capabilities** to Northstar-based applications.

Phase 1 focuses on **LLM chat integration** with strong architectural boundaries, ensuring that:
- Client applications control **provider selection and credentials**
- The platform enforces **context, governance, and observability**
- AI usage is **traceable, secure, and extensible**

This platform is built to evolve incrementally toward **RAG, Agentic AI, MCP, and advanced observability** in subsequent phases.

---

## Phase 1 Scope

### ✅ Included

- LLM chat support (OpenAI via Spring AI)
- Provider-agnostic abstraction layer
- Centralised AI execution context
- Mandatory context enforcement (tenant, user, correlation)
- Platform-level AI observability hooks
- Spring Boot auto-configuration
- Zero AI boilerplate in client applications

### ❌ Not Included (Planned Later)

- RAG (Retrieval Augmented Generation)
- Embeddings / Vector stores
- Agentic AI (Embabel, LangGraph, etc.)
- MCP servers / clients
- Streaming / structured output
- Multi-modal (image/audio/video)

---

## High-Level Architecture

```
Client Application
 ├── Spring AI Provider Starter (OpenAI, Azure, etc.)
 │
 ├── commons-ai-autoconfigure
 │    ├── AI context setup
 │    ├── Provider selection
 │    └── AI service exposure
 │
 ├── commons-ai-llm-springai-starter
 │    └── Spring AI → Northstar adapter
 │
 ├── commons-ai-llm-spi
 │    └── Provider-agnostic AI contracts
 │
 ├── commons-ai-observability-core
 │    └── AI observability model + SPI
 │
 ├── commons-ai-context
 │    └── Execution context (tenant/user/etc.)
 │
 └── commons-ai-core
      └── Pure AI domain model
```

---

## Module Overview (Phase 1)

### 1. commons-ai-core
**Purpose**
- Stable, framework-agnostic AI domain model

**Contains**
- AiPrompt
- AiResponse
- Token usage models
- Error models

**Dependencies**
- None

---

### 2. commons-ai-context
**Purpose**
- Carries execution metadata for every AI call

**Key Concepts**
- Tenant ID
- User ID
- Use case
- Correlation ID

**Key Classes**
- AiExecutionContext
- AiContextHolder

**Design Principle**
> Every AI call must have an execution context.  
> Ungoverned AI calls are rejected.

---

### 3. commons-ai-observability-core
**Purpose**
- Canonical AI observability layer

**Responsibilities**
- AI call lifecycle events
- Token usage reporting
- Cost attribution (future)
- SPI for exporters (Datadog, OTel, etc.)

---

### 4. commons-ai-llm-spi
**Purpose**
- Provider-agnostic LLM abstraction

**Key Interfaces**
- AiChatProvider
- AiChatService

---

### 5. commons-ai-llm-springai-starter
**Purpose**
- Adapter between Spring AI and Northstar AI

**Responsibilities**
- Uses Spring AI ChatModel (Spring AI 1.1.0)
- Maps responses to Northstar domain
- Translates exceptions
- Emits observability events

---

### 6. commons-ai-autoconfigure
**Purpose**
- Zero-boilerplate experience for client apps

**Responsibilities**
- Registers AI services
- Selects available providers
- Enforces execution context
- Optionally registers HTTP filters

---

## Spring AI Version Strategy (Phase 1)

**Supported Version**
```
Spring AI: 1.1.0
```

**Rationale**
- Spring AI 1.1.1+ introduced a regression where `extra_body`
  is injected into OpenAI requests.
- OpenAI rejects this field with HTTP 400.
- Spring AI 1.1.0 is stable and model-centric.

Upgrade to Spring AI 2.x will be planned in a later phase.

---

## Client Application Responsibilities

### 1. Choose AI Provider

```xml
<dependency>
  <groupId>org.springframework.ai</groupId>
  <artifactId>spring-ai-openai-spring-boot-starter</artifactId>
</dependency>
```

### 2. Configure Provider Credentials

```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}
      chat:
        options:
          model: gpt-3.5-turbo
```

### 3. Enable AI Context (Recommended)

```yaml
platform:
  ai:
    context:
      enabled: true
```

### 4. Use AI in Business Code

```java
@Service
public class SupportService {

    private final AiChatService aiChatService;

    public SupportService(AiChatService aiChatService) {
        this.aiChatService = aiChatService;
    }

    public String ask(String question) {
        return aiChatService.chat(question).result();
    }
}
```

---

## AI Execution Context Enforcement

Northstar rejects AI calls if context is missing.

**Why**
- Prevent anonymous AI usage
- Ensure tenant isolation
- Enable auditing and cost attribution

**How Context Is Set**
- HTTP requests → platform filter
- Batch / async → explicit runWithContext

---

## Dependency Rules (Strict)

- Spring AI is allowed only in:
    - commons-ai-llm-springai-starter
- Core / Context / SPI modules are Spring-agnostic
- Client apps must not call Spring AI directly
- Provider selection is always client-owned

---

## Known Limitations (Phase 1)

- Chat only (no embeddings)
- No streaming
- No structured output
- No multi-provider fallback
- No agent orchestration

---

## Roadmap

### Phase 2
- ETL pipelines for RAG
- Embeddings SPI
- Vector store integration

### Phase 3
- Agentic AI framework
- Tool orchestration
- Embabel integration

### Phase 4
- MCP server/client
- Cross-agent interoperability
- Advanced governance & ACL

---

## Design Principles Recap

- Provider agnostic
- Context first
- Fail fast
- Observable by default
- Configuration over code
- Platform owned governance

---

## Final Note

Phase 1 is intentionally minimal but strict.  
This ensures the platform is stable, secure, and extensible before adding higher-order AI capabilities.
