package co.com.crediya.logger;

import co.com.crediya.model.logs.gateway.LoggerGateway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public class LoggerAdapter implements LoggerGateway {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggerAdapter.class);

    @Override
    public Mono<Void> info(String message) {
        return Mono.fromRunnable(() -> LOGGER.info(message));
    }

    @Override
    public Mono<Void> debug(String message) {
        return Mono.fromRunnable(() -> LOGGER.debug(message));
    }

    @Override
    public Mono<Void> warn(String message) {
        return Mono.fromRunnable(() -> LOGGER.warn(message));
    }

    @Override
    public Mono<Void> error(String message, Throwable throwable) {
        return Mono.fromRunnable(() -> LOGGER.error(message, throwable));
    }
}
