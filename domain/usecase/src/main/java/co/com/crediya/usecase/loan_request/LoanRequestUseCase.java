package co.com.crediya.usecase.loan_request;

import co.com.crediya.model.constants.BusinessLogicConstants;
import co.com.crediya.model.loan_request.LoanRequest;
import co.com.crediya.model.exceptions.BusinessLogicException;
import co.com.crediya.model.logs.gateway.LoggerGateway;
import co.com.crediya.model.transaction.gateway.TransactionalGateway;
import co.com.crediya.model.loan_request.gateway.LoanRequestGateway;
import co.com.crediya.model.loan_type.gateway.LoanTypeGateway;
import co.com.crediya.model.status.gateway.StatusGateway;
import co.com.crediya.usecase.loan_request.utils.LoanRequestUtils;
import reactor.core.publisher.Mono;

public class LoanRequestUseCase {
    private final LoanRequestGateway loanRequestGateway;
    private final LoanTypeGateway loanTypeGateway;
    private final StatusGateway statusGateway;
    private final LoggerGateway loggerGateway;
    private final TransactionalGateway transactionalGateway;

    public LoanRequestUseCase(
            LoanRequestGateway loanRequestGateway,
            LoanTypeGateway loanTypeGateway,
            StatusGateway statusGateway,
            LoggerGateway loggerGateway,
            TransactionalGateway transactionalGateway
    ) {
        this.loanRequestGateway = loanRequestGateway;
        this.loanTypeGateway = loanTypeGateway;
        this.statusGateway = statusGateway;
        this.loggerGateway = loggerGateway;
        this.transactionalGateway = transactionalGateway;
    }

    public Mono<LoanRequest> createLoanRequest(LoanRequest loanRequest) {
        return loggerGateway.info("Validating loan request for email: " + loanRequest.getEmail())
                .then(Mono.just(loanRequest)
                        .doOnNext(LoanRequestUtils::validateLoanRequest))
                .flatMap(request -> loanTypeGateway.findLoanTypeByName(request.getLoanType().getName())
                        .switchIfEmpty(Mono.error(new BusinessLogicException(
                                BusinessLogicConstants.INVALID_LOAN_TYPE_CODE,
                                BusinessLogicConstants.INVALID_LOAN_TYPE_MESSAGE))))
                .flatMap(type -> statusGateway.findStatusByName("Pending review")
                        .switchIfEmpty(Mono.error(new BusinessLogicException(
                                BusinessLogicConstants.INVALID_STATUS_CODE,
                                BusinessLogicConstants.INVALID_STATUS_MESSAGE))))
                .flatMap(status -> {
                    LoanRequest updated = loanRequest.toBuilder().status(status).build();
                    return loggerGateway.info("Saving loan request for email: " + updated.getEmail())
                            .then(transactionalGateway.executeInTransaction(
                                    loanRequestGateway.save(updated)));
                })
                .doOnSuccess(saved -> loggerGateway.info("Loan request saved successfully for email: " + saved.getEmail()))
                .onErrorResume(BusinessLogicException.class, e ->
                        loggerGateway.error("Error processing loan request: " + e.getMessage(), e)
                                .then(Mono.error(e)));
    }
}