package com.arch.northstar.ai.observability.spi;

import com.arch.northstar.ai.observability.model.AiObservation;

/**
 * SPI for publishing AI observability events.
 */
public interface AiObservationPublisher {

    /**
     * Publish an AI observation.
     *
     * @param observation immutable AI observation event
     */
    void publish(AiObservation observation);
}
