package com.arch.northstar.ai.observability.lifecycle;

import com.arch.northstar.ai.observability.model.AiObservation;
import com.arch.northstar.ai.observability.model.AiObservationStatus;
import com.arch.northstar.ai.observability.spi.AiObservationPublisher;

import java.time.Instant;
import java.util.function.Consumer;

/**
 * Scoped lifecycle helper for AI observations.
 */
public final class AiObservationScope implements AutoCloseable {

    private final AiObservationPublisher publisher;
    private final Consumer<AiObservation> finalizer;
    private final Instant startTime;

    private boolean closed;

    private AiObservationScope(
            AiObservationPublisher publisher,
            Consumer<AiObservation> finalizer) {

        this.publisher = publisher;
        this.finalizer = finalizer;
        this.startTime = Instant.now();
        this.closed = false;
    }

    public static AiObservationScope start(
            AiObservationPublisher publisher,
            Consumer<AiObservation> finalizer) {

        return new AiObservationScope(publisher, finalizer);
    }

    public void success(AiObservation observation) {
        publish(observation, AiObservationStatus.SUCCESS, null);
    }

    public void failure(AiObservation observation, Throwable error) {
        publish(observation, AiObservationStatus.FAILURE, error);
    }

    private void publish(
            AiObservation observation,
            AiObservationStatus status,
            Throwable error) {

        if (closed) return;

        AiObservation completed = new AiObservation(
                observation.operationName(),
                observation.promptHash(),
                observation.context(),
                observation.modelInfo(),
                observation.tokenUsage(),
                observation.costEstimate(),
                status,
                error != null ? error.getMessage() : null,
                startTime,
                Instant.now(),
                observation.attributes()
        );

        publisher.publish(completed);
        closed = true;
    }

    @Override
    public void close() {
        closed = true;
    }
}
