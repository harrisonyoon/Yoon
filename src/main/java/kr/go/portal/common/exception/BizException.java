package kr.go.portal.common.exception;

/**
 * 비즈니스 로직 예외
 */
public class BizException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final String errorCode;

    public BizException(String message) {
        super(message);
        this.errorCode = "BIZ_ERR";
    }

    public BizException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() { return errorCode; }
}
