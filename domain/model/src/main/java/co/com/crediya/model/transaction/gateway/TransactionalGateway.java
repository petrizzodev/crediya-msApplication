package co.com.crediya.model.transaction.gateway;

import reactor.core.publisher.Mono;

public interface TransactionalGateway {
    <T> Mono<T> executeInTransaction(Mono<T> operation);
}
