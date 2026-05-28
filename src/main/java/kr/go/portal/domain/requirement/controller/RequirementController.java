package kr.go.portal.domain.requirement.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.requirement.service.RequirementService;
import kr.go.portal.domain.requirement.vo.RequirementVO;
import kr.go.portal.domain.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

/**
 * 연계소요 관리 컨트롤러
 */
@Controller
@RequestMapping("/requirement")
public class RequirementController {

    @Autowired private RequirementService reqService;

    /** 소요신청 목록 화면 */
    @GetMapping("/listView.do")
    public String listView(RequirementVO vo, ModelMap model) {
        model.addAttribute("list", reqService.getReqList(vo));
        model.addAttribute("totalCnt", reqService.getReqListCnt(vo));
        model.addAttribute("searchVO", vo);
        return "requirement/list";
    }

    /** 소요신청 목록 (AJAX) */
    @GetMapping("/list.do")
    @ResponseBody
    public ApiResponse<List<RequirementVO>> list(RequirementVO vo) {
        return ApiResponse.ok(reqService.getReqList(vo), reqService.getReqListCnt(vo));
    }

    /** 소요신청 등록 화면 */
    @GetMapping("/registView.do")
    public String registView(ModelMap model) {
        model.addAttribute("reqVO", new RequirementVO());
        return "requirement/regist";
    }

    /** 소요신청 등록 */
    @PostMapping("/regist.do")
    @ResponseBody
    public ApiResponse<Long> regist(@RequestBody RequirementVO vo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        Long reqNo = reqService.insertReq(vo, loginUser.getUserId());
        return ApiResponse.ok(reqNo);
    }

    /** 소요신청 상세 화면 */
    @GetMapping("/detailView.do")
    public String detailView(@RequestParam Long reqNo, ModelMap model) {
        model.addAttribute("reqVO", reqService.getReq(reqNo));
        return "requirement/detail";
    }

    /** 소요신청 제출 */
    @PostMapping("/submit.do")
    @ResponseBody
    public ApiResponse<Void> submit(@RequestParam Long reqNo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        reqService.submitReq(reqNo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 소요신청 검토 */
    @PostMapping("/review.do")
    @ResponseBody
    public ApiResponse<Void> review(@RequestParam Long reqNo,
                                    @RequestParam(required=false) String memo,
                                    HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        reqService.reviewReq(reqNo, memo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 소요신청 승인 */
    @PostMapping("/approve.do")
    @ResponseBody
    public ApiResponse<Void> approve(@RequestParam Long reqNo,
                                     @RequestParam(required=false) String memo,
                                     HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        reqService.approveReq(reqNo, memo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 소요신청 반려 */
    @PostMapping("/reject.do")
    @ResponseBody
    public ApiResponse<Void> reject(@RequestParam Long reqNo,
                                    @RequestParam String reason,
                                    HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        reqService.rejectReq(reqNo, reason, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 신청정보 검증 */
    @PostMapping("/validate.do")
    @ResponseBody
    public ApiResponse<Void> validate(@RequestParam Long reqNo,
                                      @RequestParam String resultCd,
                                      @RequestParam(required=false) String memo,
                                      HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        reqService.validateReq(reqNo, resultCd, memo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 소요신청 통계 */
    @GetMapping("/stat.do")
    @ResponseBody
    public ApiResponse<List<Map<String,Object>>> stat() {
        return ApiResponse.ok(reqService.getReqStatusStat());
    }
}
