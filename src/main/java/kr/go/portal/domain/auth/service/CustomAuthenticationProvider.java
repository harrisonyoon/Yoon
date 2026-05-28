package kr.go.portal.domain.auth.service;

import kr.go.portal.domain.user.mapper.UserMapper;
import kr.go.portal.domain.user.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.Collections;

/**
 * 커스텀 인증 프로바이더
 * - DB 기반 사용자 인증
 * - 로그인 성공 시 세션에 loginIp 저장 (IP 차단 기반)
 * - 로그인 실패 횟수 관리 및 계정 잠금
 */
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

    private static final Logger log = LoggerFactory.getLogger(CustomAuthenticationProvider.class);

    @Autowired private UserMapper          userMapper;
    @Autowired private BCryptPasswordEncoder passwordEncoder;
    @Autowired private UserLogService      userLogService;

    @Override
    public Authentication authenticate(Authentication authentication)
            throws AuthenticationException {

        String userId  = authentication.getName();
        String rawPwd  = (String) authentication.getCredentials();
        String clientIp = getClientIp();

        UserVO user = userMapper.selectUserByIdForLogin(userId);

        // 존재하지 않는 사용자
        if (user == null) {
            userLogService.insertLoginLog(userId, clientIp, "FAIL", "존재하지 않는 사용자");
            throw new BadCredentialsException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        // 계정 잠금 확인
        if ("Y".equals(user.getLockYn())) {
            userLogService.insertLoginLog(userId, clientIp, "FAIL", "계정 잠금");
            throw new LockedException("계정이 잠겨있습니다. 관리자에게 문의하세요.");
        }

        // 사용여부 확인
        if (!"Y".equals(user.getUseYn())) {
            userLogService.insertLoginLog(userId, clientIp, "FAIL", "사용불가 계정");
            throw new DisabledException("사용이 중지된 계정입니다.");
        }

        // 비밀번호 검증
        if (!passwordEncoder.matches(rawPwd, user.getUserPwd())) {
            userMapper.updateLoginFail(userId);
            userLogService.insertLoginLog(userId, clientIp, "FAIL", "비밀번호 불일치");
            // 잠금 여부 재조회
            UserVO updated = userMapper.selectUserByIdForLogin(userId);
            if ("Y".equals(updated.getLockYn())) {
                throw new LockedException("로그인 실패 횟수 초과로 계정이 잠겼습니다.");
            }
            throw new BadCredentialsException("아이디 또는 비밀번호가 올바르지 않습니다.");
        }

        // 로그인 성공 처리
        user.setLastLoginIp(clientIp);
        userMapper.updateLoginSuccess(user);
        userLogService.insertLoginLog(userId, clientIp, "SUCCESS", null);

        // 세션에 로그인IP 저장 (IP 차단 인터셉터 사용)
        ServletRequestAttributes attr =
            (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
        HttpServletRequest request = attr.getRequest();
        HttpSession session = request.getSession(true);
        session.setAttribute("loginUser", user);
        session.setAttribute("loginIp",   clientIp);

        log.info("[Auth] 로그인 성공 - userId: {}, ip: {}", userId, clientIp);

        return new UsernamePasswordAuthenticationToken(
            user, rawPwd,
            Collections.singleton(new SimpleGrantedAuthority("ROLE_" + user.getRolecd()))
        );
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

    private String getClientIp() {
        try {
            ServletRequestAttributes attr =
                (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
            HttpServletRequest request = attr.getRequest();
            String ip = request.getHeader("X-Forwarded-For");
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            return ip != null && ip.contains(",") ? ip.split(",")[0].trim() : ip;
        } catch (Exception e) {
            return "UNKNOWN";
        }
    }
}
