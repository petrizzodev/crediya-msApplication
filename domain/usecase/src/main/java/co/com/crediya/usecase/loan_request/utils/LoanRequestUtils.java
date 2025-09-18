package co.com.crediya.usecase.loan_request.utils;

import co.com.crediya.model.constants.BusinessLogicConstants;
import co.com.crediya.model.loan_request.LoanRequest;
import co.com.crediya.model.exceptions.BusinessLogicException;
import co.com.crediya.usecase.utils.ValidationUtils;

import java.math.BigDecimal;

public final class LoanRequestUtils {
    private LoanRequestUtils() {
    }

    public static void validateLoanRequest(LoanRequest loanRequest) {
        ValidationUtils.validateNotNull(loanRequest, BusinessLogicConstants.INVALID_AMOUNT_CODE,
                BusinessLogicConstants.INVALID_AMOUNT_MESSAGE);
        ValidationUtils.validateNotNull(loanRequest.getAmount(), BusinessLogicConstants.INVALID_AMOUNT_CODE,
                BusinessLogicConstants.INVALID_AMOUNT_MESSAGE);
        ValidationUtils.validateNotNull(loanRequest.getLoanType(), BusinessLogicConstants.INVALID_LOAN_TYPE_CODE,
                BusinessLogicConstants.INVALID_LOAN_TYPE_MESSAGE);
        ValidationUtils.validateNotNull(loanRequest.getStatus(), BusinessLogicConstants.INVALID_STATUS_CODE,
                BusinessLogicConstants.INVALID_STATUS_MESSAGE);
        ValidationUtils.validateEmail(loanRequest.getEmail(), BusinessLogicConstants.INVALID_EMAIL_CODE,
                BusinessLogicConstants.INVALID_EMAIL_MESSAGE);

        if (loanRequest.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessLogicException(BusinessLogicConstants.INVALID_AMOUNT_CODE,
                    BusinessLogicConstants.INVALID_AMOUNT_MESSAGE);
        }
        if (loanRequest.getTerm() <= 0) {
            throw new BusinessLogicException(BusinessLogicConstants.INVALID_TERM_CODE,
                    BusinessLogicConstants.INVALID_TERM_MESSAGE);
        }
        if (loanRequest.getAmount().compareTo(loanRequest.getLoanType().getMinAmount()) < 0 ||
                loanRequest.getAmount().compareTo(loanRequest.getLoanType().getMaxAmount()) > 0) {
            throw new BusinessLogicException(BusinessLogicConstants.INVALID_AMOUNT_CODE,
                    BusinessLogicConstants.INVALID_AMOUNT_MESSAGE);
        }
    }
}