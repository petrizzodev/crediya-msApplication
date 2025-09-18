package co.com.crediya.r2dbc;

import co.com.crediya.model.loan_request.LoanRequest;
import co.com.crediya.model.loan_type.LoanType;
import co.com.crediya.model.status.Status;
import co.com.crediya.model.loan_request.gateway.LoanRequestGateway;
import co.com.crediya.model.loan_type.gateway.LoanTypeGateway;
import co.com.crediya.model.status.gateway.StatusGateway;
import co.com.crediya.r2dbc.entity.LoanRequestEntity;
import co.com.crediya.r2dbc.entity.LoanTypeEntity;
import co.com.crediya.r2dbc.entity.StatusEntity;
import co.com.crediya.r2dbc.helper.ReactiveAdapterOperations;
import co.com.crediya.r2dbc.mapper.PersistenceMapper;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class LoanRequestRepositoryAdapter
        extends ReactiveAdapterOperations<LoanRequest, LoanRequestEntity, Long, LoanRequestEntityRepository>
        implements LoanRequestGateway, LoanTypeGateway, StatusGateway {

    private final PersistenceMapper mapper;

    public LoanRequestRepositoryAdapter(LoanRequestEntityRepository repository, PersistenceMapper mapper) {
        super(repository, LoanRequest.class);
        this.mapper = mapper;
    }

    @Override
    public Mono<LoanRequest> save(LoanRequest loanRequest) {
        return super.save(mapper.toEntity(loanRequest));
    }

    @Override
    public Mono<Status> findStatusByName(String name) {
        return repository.findStatusByName(name)
                .map(mapper::toDomain);
    }

    @Override
    public Mono<LoanType> findLoanTypeByName(String name) {
        return repository.findLoanTypeByName(name)
                .map(mapper::toDomain);
    }

    @Override
    protected LoanRequest toDomain(LoanRequestEntity entity) {
        return mapper.toDomain(entity);
    }

    @Override
    protected LoanRequestEntity toEntity(LoanRequest domain) {
        return mapper.toEntity(domain);
    }
}