package kr.go.portal.common.util;

import java.io.Serializable;

/**
 * REST API 공통 응답 래퍼
 */
public class ApiResponse<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    private boolean success;
    private String  message;
    private T       data;
    private int     totalCount;
    private String  errorCode;

    private ApiResponse() {}

    public static <T> ApiResponse<T> ok(T data) {
        ApiResponse<T> res = new ApiResponse<>();
        res.success = true;
        res.message = "처리되었습니다.";
        res.data    = data;
        return res;
    }

    public static <T> ApiResponse<T> ok(T data, int totalCount) {
        ApiResponse<T> res = ok(data);
        res.totalCount = totalCount;
        return res;
    }

    public static <T> ApiResponse<T> fail(String message) {
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.message = message;
        return res;
    }

    public static <T> ApiResponse<T> fail(String errorCode, String message) {
        ApiResponse<T> res = fail(message);
        res.errorCode = errorCode;
        return res;
    }

    public boolean isSuccess()    { return success; }
    public String  getMessage()   { return message; }
    public T       getData()      { return data; }
    public int     getTotalCount(){ return totalCount; }
    public String  getErrorCode() { return errorCode; }
}
