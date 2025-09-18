package co.com.crediya.model.loan_request.gateway;

import reactor.core.publisher.Mono;
import co.com.crediya.model.loan_request.LoanRequest;

public interface LoanRequestGateway {
    Mono<LoanRequest> save(LoanRequest loanRequest);
}
