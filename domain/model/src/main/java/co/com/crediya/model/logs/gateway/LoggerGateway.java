package co.com.crediya.model.logs.gateway;

import reactor.core.publisher.Mono;

public interface LoggerGateway {
    Mono<Void> info(String message);
    Mono<Void> debug(String message);
    Mono<Void> warn(String message);
    Mono<Void> error(String message, Throwable throwable);
}
