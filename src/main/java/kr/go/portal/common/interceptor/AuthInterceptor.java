package kr.go.portal.common.interceptor;

import kr.go.portal.domain.user.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 인증 인터셉터 - 로그인 여부 확인
 */
public class AuthInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(AuthInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loginUser") == null) {
            String requestURI = request.getRequestURI();
            log.warn("[AuthInterceptor] 미인증 접근 시도: {}", requestURI);

            // AJAX 요청 처리
            if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"success\":false,\"message\":\"세션이 만료되었습니다.\"}");
                return false;
            }

            response.sendRedirect(request.getContextPath() + "/auth/loginView.do");
            return false;
        }

        return true;
    }
}
