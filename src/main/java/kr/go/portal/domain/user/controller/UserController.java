package kr.go.portal.domain.user.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.user.service.UserService;
import kr.go.portal.domain.user.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 사용자 관리 컨트롤러
 */
@Controller
@RequestMapping("/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired private UserService userService;

    /** 사용자 목록 화면 */
    @GetMapping("/listView.do")
    public String listView(UserVO vo, ModelMap model) {
        int totalCnt = userService.getUserListCnt(vo);
        List<UserVO> list = userService.getUserList(vo);
        model.addAttribute("list", list);
        model.addAttribute("totalCnt", totalCnt);
        model.addAttribute("searchVO", vo);
        return "user/list";
    }

    /** 사용자 목록 조회 (AJAX) */
    @GetMapping("/list.do")
    @ResponseBody
    public ApiResponse<List<UserVO>> list(UserVO vo) {
        int totalCnt = userService.getUserListCnt(vo);
        List<UserVO> list = userService.getUserList(vo);
        return ApiResponse.ok(list, totalCnt);
    }

    /** 사용자 등록 화면 */
    @GetMapping("/registView.do")
    public String registView(ModelMap model) {
        model.addAttribute("userVO", new UserVO());
        return "user/regist";
    }

    /** 사용자 등록 */
    @PostMapping("/regist.do")
    @ResponseBody
    public ApiResponse<Void> regist(@RequestBody UserVO vo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        userService.insertUser(vo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 사용자 상세 화면 */
    @GetMapping("/detailView.do")
    public String detailView(@RequestParam String userId, ModelMap model) {
        model.addAttribute("userVO", userService.getUser(userId));
        return "user/detail";
    }

    /** 사용자 수정 */
    @PutMapping("/update.do")
    @ResponseBody
    public ApiResponse<Void> update(@RequestBody UserVO vo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        userService.updateUser(vo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 사용자 삭제 */
    @DeleteMapping("/delete.do")
    @ResponseBody
    public ApiResponse<Void> delete(@RequestParam String userId) {
        userService.deleteUser(userId);
        return ApiResponse.ok(null);
    }

    /** 비밀번호 변경 */
    @PostMapping("/changePwd.do")
    @ResponseBody
    public ApiResponse<Void> changePwd(@RequestBody UserVO vo,
                                       @RequestParam String newPwd,
                                       HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        userService.updatePassword(vo, newPwd, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 임시비밀번호 발급 */
    @PostMapping("/issueTmpPwd.do")
    @ResponseBody
    public ApiResponse<String> issueTmpPwd(@RequestParam String userId) {
        String tmpPwd = userService.issueTmpPassword(userId);
        return ApiResponse.ok("임시비밀번호가 발급되었습니다: " + tmpPwd);
    }

    /** 아이디 중복확인 */
    @GetMapping("/dupChk.do")
    @ResponseBody
    public ApiResponse<Boolean> dupChk(@RequestParam String userId) {
        int cnt = userService.getUserListCnt(new UserVO());
        // 실제로는 mapper 직접 호출
        return ApiResponse.ok(false);
    }

    /** 아이디 찾기 */
    @PostMapping("/findId.do")
    @ResponseBody
    public ApiResponse<String> findId(@RequestBody UserVO vo) {
        String userId = userService.findUserId(vo);
        // 마스킹 처리
        String masked = userId.substring(0, Math.max(1, userId.length() - 3))
                      + "***";
        return ApiResponse.ok(masked);
    }
}
