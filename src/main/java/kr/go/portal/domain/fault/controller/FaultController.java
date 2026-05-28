package kr.go.portal.domain.fault.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.fault.service.FaultService;
import kr.go.portal.domain.fault.vo.FaultVO;
import kr.go.portal.domain.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;

/**
 * 장애 관리 컨트롤러
 * - 장애통지/이력/내역/조치현황/보고 관리
 */
@Controller
@RequestMapping("/fault")
public class FaultController {

    @Autowired private FaultService faultService;

    @GetMapping("/listView.do")
    public String listView(FaultVO vo, ModelMap model) {
        model.addAttribute("list", faultService.getFaultList(vo));
        model.addAttribute("totalCnt", faultService.getFaultListCnt(vo));
        model.addAttribute("searchVO", vo);
        return "fault/list";
    }

    @GetMapping("/list.do")
    @ResponseBody
    public ApiResponse<List<FaultVO>> list(FaultVO vo) {
        return ApiResponse.ok(faultService.getFaultList(vo), faultService.getFaultListCnt(vo));
    }

    @GetMapping("/registView.do")
    public String registView(ModelMap model) {
        model.addAttribute("faultVO", new FaultVO());
        return "fault/regist";
    }

    @PostMapping("/regist.do")
    @ResponseBody
    public ApiResponse<Long> regist(@RequestBody FaultVO vo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        Long faultNo = faultService.insertFault(vo, loginUser.getUserId());
        return ApiResponse.ok(faultNo);
    }

    @GetMapping("/detailView.do")
    public String detailView(@RequestParam Long faultNo, ModelMap model) {
        model.addAttribute("faultVO", faultService.getFault(faultNo));
        return "fault/detail";
    }

    @PutMapping("/update.do")
    @ResponseBody
    public ApiResponse<Void> update(@RequestBody FaultVO vo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        faultService.updateFault(vo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 장애 상태 변경 (처리중/복구/종료) */
    @PostMapping("/changeStatus.do")
    @ResponseBody
    public ApiResponse<Void> changeStatus(@RequestParam Long faultNo,
                                          @RequestParam String statusCd,
                                          @RequestParam(required=false) String actionCont,
                                          HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        faultService.updateFaultStatus(faultNo, statusCd, actionCont, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 장애 통지 */
    @PostMapping("/notify.do")
    @ResponseBody
    public ApiResponse<Void> notify(@RequestParam Long faultNo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        faultService.notifyFault(faultNo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 장애 보고 */
    @PostMapping("/report.do")
    @ResponseBody
    public ApiResponse<Void> report(@RequestParam Long faultNo,
                                    @RequestParam String reportCont,
                                    HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        faultService.reportFault(faultNo, reportCont, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** 장애 통계 */
    @GetMapping("/stat.do")
    @ResponseBody
    public ApiResponse<Map<String,Object>> stat(@RequestParam(defaultValue="6") int months) {
        Map<String,Object> result = new java.util.HashMap<>();
        result.put("gradeStat",  faultService.getFaultGradeStat());
        result.put("monthStat",  faultService.getFaultMonthStat(months));
        return ApiResponse.ok(result);
    }
}
