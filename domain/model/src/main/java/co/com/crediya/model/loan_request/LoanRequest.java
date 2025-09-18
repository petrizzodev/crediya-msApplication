package co.com.crediya.model.loan_request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import co.com.crediya.model.status.Status;
import co.com.crediya.model.loan_type.LoanType;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class LoanRequest {
    private BigDecimal amount;
    private int term;
    private String email;
    private Status status;
    private LoanType loanType;

    public static LoanRequest newLoanRequest(BigDecimal amount, int term, String email, LoanType loanType) {
        return LoanRequest.builder()
                .amount(amount)
                .term(term)
                .email(email)
                .status(Status.pendingReview())
                .loanType(loanType)
                .build();
    }
}
