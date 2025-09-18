package co.com.crediya.model.constants;

public class BusinessLogicConstants {
    private BusinessLogicConstants() {
    }

    public static final String INVALID_AMOUNT_CODE = "ERR_LOAN_001";
    public static final String INVALID_AMOUNT_MESSAGE = "The loan amount must be greater than zero and within the allowed range for the selected loan type.";

    public static final String INVALID_TERM_CODE = "ERR_LOAN_002";
    public static final String INVALID_TERM_MESSAGE = "The loan term must be greater than zero.";

    public static final String INVALID_EMAIL_CODE = "ERR_LOAN_003";
    public static final String INVALID_EMAIL_MESSAGE = "The provided email is invalid or empty.";

    public static final String INVALID_LOAN_TYPE_CODE = "ERR_LOAN_004";
    public static final String INVALID_LOAN_TYPE_MESSAGE = "The selected loan type does not exist.";

    public static final String INVALID_STATUS_CODE = "ERR_LOAN_005";
    public static final String INVALID_STATUS_MESSAGE = "The initial status for the loan request is not valid.";
}
