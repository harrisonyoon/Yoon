package kr.go.portal.common.advice;

import kr.go.portal.common.exception.BizException;
import kr.go.portal.common.util.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;

/**
 * 전역 예외 핸들러
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 비즈니스 예외 처리 (AJAX / 일반 요청 구분)
     */
    @ExceptionHandler(BizException.class)
    public Object handleBizException(BizException e, HttpServletRequest request) {
        log.warn("[BizException] {}", e.getMessage());
        if (isAjaxRequest(request)) {
            return ApiResponse.fail(e.getErrorCode(), e.getMessage());
        }
        ModelAndView mav = new ModelAndView("common/error");
        mav.addObject("errorMessage", e.getMessage());
        return mav;
    }

    /**
     * 일반 예외 처리
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Object handleException(Exception e, HttpServletRequest request) {
        log.error("[Exception] URI: {} | {}", request.getRequestURI(), e.getMessage(), e);
        if (isAjaxRequest(request)) {
            return ApiResponse.fail("SYS_ERR", "시스템 오류가 발생했습니다. 관리자에게 문의하세요.");
        }
        ModelAndView mav = new ModelAndView("common/error500");
        mav.addObject("errorMessage", "시스템 오류가 발생했습니다.");
        return mav;
    }

    private boolean isAjaxRequest(HttpServletRequest request) {
        return "XMLHttpRequest".equals(request.getHeader("X-Requested-With"))
            || (request.getContentType() != null
                && request.getContentType().contains("application/json"));
    }
}
