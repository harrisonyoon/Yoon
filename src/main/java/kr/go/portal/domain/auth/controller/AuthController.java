package kr.go.portal.domain.auth.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.user.service.UserService;
import kr.go.portal.domain.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * 인증 컨트롤러 (로그인/로그아웃/비밀번호 변경)
 */
@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired private UserService userService;

    /** 로그인 화면 */
    @GetMapping("/loginView.do")
    public String loginView(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            ModelMap model) {
        model.addAttribute("error",  error);
        model.addAttribute("logout", logout);
        return "auth/loginView";
    }

    /** 비밀번호 변경 화면 (임시비밀번호 강제 변경 포함) */
    @GetMapping("/changePwdView.do")
    public String changePwdView(@RequestParam(required = false) String force,
                                ModelMap model) {
        model.addAttribute("force", force);
        return "auth/changePwd";
    }

    /** 비밀번호 변경 처리 */
    @PostMapping("/changePwd.do")
    @ResponseBody
    public ApiResponse<Void> changePwd(@RequestParam String currentPwd,
                                       @RequestParam String newPwd,
                                       @RequestParam String confirmPwd,
                                       HttpSession session) {
        if (!newPwd.equals(confirmPwd)) {
            return ApiResponse.fail("PWD_MISMATCH", "새 비밀번호와 확인 비밀번호가 일치하지 않습니다.");
        }
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        UserVO vo = new UserVO();
        vo.setUserId(loginUser.getUserId());
        vo.setUserPwd(currentPwd);
        userService.updatePassword(vo, newPwd, loginUser.getUserId());

        // 세션 임시비밀번호 플래그 초기화
        loginUser.setTmpPwdYn("N");
        session.setAttribute("loginUser", loginUser);
        return ApiResponse.ok(null);
    }

    /** 아이디 찾기 화면 */
    @GetMapping("/findIdView.do")
    public String findIdView() {
        return "auth/findId";
    }

    /** 아이디 찾기 처리 */
    @PostMapping("/findId.do")
    @ResponseBody
    public ApiResponse<String> findId(@RequestBody UserVO vo) {
        String userId = userService.findUserId(vo);
        String masked = userId.substring(0, Math.max(1, userId.length() - 3)) + "***";
        return ApiResponse.ok(masked);
    }
}
