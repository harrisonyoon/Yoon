package kr.go.portal.common.interceptor;

import kr.go.portal.domain.user.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * IP 차단 인터셉터
 * - 로그인한 IP와 다른 IP에서 접속 시 차단 및 로그 기록
 */
public class LoginIpInterceptor implements HandlerInterceptor {

    private static final Logger log = LoggerFactory.getLogger(LoginIpInterceptor.class);

    @Autowired
    private kr.go.portal.domain.auth.service.UserLogService userLogService;

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession(false);
        if (session == null) return true;

        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        if (loginUser == null) return true;

        String sessionIp  = (String) session.getAttribute("loginIp");
        String currentIp  = getClientIp(request);

        // 로그인 시 저장된 IP와 현재 IP 비교
        if (sessionIp != null && !sessionIp.equals(currentIp)) {
            log.warn("[IPInterceptor] IP 불일치 차단 - 사용자: {}, 로그인IP: {}, 현재IP: {}",
                    loginUser.getUserId(), sessionIp, currentIp);

            // 로그 기록
            userLogService.insertIpMismatchLog(
                loginUser.getUserId(), sessionIp, currentIp, request.getRequestURI());

            // 세션 무효화
            session.invalidate();

            String msg = "다른 IP에서의 접속이 감지되어 로그아웃 처리되었습니다.\\n(로그인IP: " + sessionIp + ", 현재IP: " + currentIp + ")";

            if ("XMLHttpRequest".equals(request.getHeader("X-Requested-With"))) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.setContentType("application/json;charset=UTF-8");
                response.getWriter().write("{\"success\":false,\"message\":\"" + msg + "\",\"code\":\"IP_MISMATCH\"}");
                return false;
            }

            response.sendRedirect(request.getContextPath()
                    + "/auth/loginView.do?error=IP_MISMATCH&loginIp=" + sessionIp);
            return false;
        }

        return true;
    }

    /**
     * 클라이언트 실제 IP 추출 (프록시/로드밸런서 고려)
     */
    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 다중 IP의 경우 첫 번째 사용
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}
