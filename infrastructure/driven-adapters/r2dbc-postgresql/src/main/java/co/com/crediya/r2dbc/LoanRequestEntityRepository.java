package co.com.crediya.r2dbc;

import co.com.crediya.r2dbc.entity.LoanRequestEntity;
import co.com.crediya.r2dbc.entity.LoanTypeEntity;
import co.com.crediya.r2dbc.entity.StatusEntity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface LoanRequestEntityRepository extends ReactiveCrudRepository<LoanRequestEntity, Long> {
    @Query("SELECT * FROM estados WHERE name = :name")
    Mono<StatusEntity> findStatusByName(String name);

    @Query("SELECT * FROM tipos_prestamo WHERE name = :name")
    Mono<LoanTypeEntity> findLoanTypeByName(String name);
}