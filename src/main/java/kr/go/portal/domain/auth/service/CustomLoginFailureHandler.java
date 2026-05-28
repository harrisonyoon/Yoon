package kr.go.portal.domain.auth.service;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

/**
 * 로그인 실패 핸들러
 */
@Component
public class CustomLoginFailureHandler extends SimpleUrlAuthenticationFailureHandler {

    @Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception) throws IOException {
        String errorMsg;
        String errorCode;

        if (exception instanceof LockedException) {
            errorMsg  = exception.getMessage();
            errorCode = "LOCKED";
        } else if (exception instanceof DisabledException) {
            errorMsg  = exception.getMessage();
            errorCode = "DISABLED";
        } else if (exception instanceof BadCredentialsException) {
            errorMsg  = exception.getMessage();
            errorCode = "BAD_CREDENTIALS";
        } else {
            errorMsg  = "로그인 처리 중 오류가 발생했습니다.";
            errorCode = "UNKNOWN";
        }

        String redirectUrl = request.getContextPath()
            + "/auth/loginView.do?error=" + errorCode
            + "&msg=" + URLEncoder.encode(errorMsg, "UTF-8");

        response.sendRedirect(redirectUrl);
    }
}
