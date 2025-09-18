package co.com.crediya.model.loan_type.gateway;

import reactor.core.publisher.Mono;
import co.com.crediya.model.loan_type.LoanType;

public interface LoanTypeGateway {
    Mono<LoanType> findLoanTypeByName(String name);
}