package co.com.crediya.r2dbc.config;

import reactor.core.publisher.Mono;
import co.com.crediya.model.transaction.gateway.TransactionalGateway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
public class TransactionConfig {

    @Bean
    public TransactionalGateway transactionalGateway(DatabaseClient databaseClient, TransactionalOperator transactionalOperator) {
        return new TransactionalGateway() {
            @Override
            public <T> Mono<T> executeInTransaction(Mono<T> operation) {
                return transactionalOperator.transactional(operation);
            }
        };
    }
}
