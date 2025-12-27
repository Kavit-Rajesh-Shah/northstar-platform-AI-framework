package com.arch.northstar.ai.observability.noop;

import com.arch.northstar.ai.observability.model.AiObservation;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;

/**
 * No-op implementation used when no publisher is configured.
 */
public final class NoOpAiObservationPublisher
        implements AiObservationPublisher {

    @Override
    public void publish(AiObservation observation) {
        // intentionally no-op
    }
}