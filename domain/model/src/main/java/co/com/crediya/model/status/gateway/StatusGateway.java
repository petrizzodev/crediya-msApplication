package co.com.crediya.model.status.gateway;

import reactor.core.publisher.Mono;
import co.com.crediya.model.status.Status;

public interface StatusGateway {
    Mono<Status> findStatusByName(String name);
}