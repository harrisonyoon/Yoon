package kr.go.portal.domain.auth.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 로그인 성공 핸들러
 */
@Component
public class CustomLoginSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        // 임시비밀번호 사용 중이면 비밀번호 변경 페이지로 이동
        kr.go.portal.domain.user.vo.UserVO user =
            (kr.go.portal.domain.user.vo.UserVO) authentication.getPrincipal();

        if ("Y".equals(user.getTmpPwdYn())) {
            response.sendRedirect(request.getContextPath() + "/auth/changePwdView.do?force=Y");
        } else {
            response.sendRedirect(request.getContextPath() + "/portal/main.do");
        }
    }
}
