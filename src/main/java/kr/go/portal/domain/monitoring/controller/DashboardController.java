package kr.go.portal.domain.monitoring.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.fault.service.FaultService;
import kr.go.portal.domain.fault.vo.FaultVO;
import kr.go.portal.domain.monitoring.service.MonitoringService;
import kr.go.portal.domain.monitoring.vo.MonitoringVO;
import kr.go.portal.domain.requirement.service.RequirementService;
import kr.go.portal.domain.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.Map;

/**
 * 포털 메인 / 대시보드 컨트롤러
 */
@Controller
@RequestMapping("/portal")
public class DashboardController {

    @Autowired private MonitoringService monitoringService;
    @Autowired private FaultService      faultService;
    @Autowired private RequirementService reqService;

    /** 포털 메인 */
    @GetMapping("/main.do")
    public String main(HttpSession session, ModelMap model) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        model.addAttribute("loginUser", loginUser);

        // 요약 정보
        model.addAttribute("todayTxCnt",    monitoringService.getTodayTxCnt());
        model.addAttribute("activeFaultCnt", faultService.getFaultListCnt(activeFilter()));
        model.addAttribute("pendingReqCnt",  reqService.getReqListCnt(pendingReqFilter()));

        // 최근 장애 5건
        FaultVO faultVO = new FaultVO();
        faultVO.setRecordCountPerPage(5);
        faultVO.setPageIndex(1);
        model.addAttribute("recentFaultList", faultService.getFaultList(faultVO));

        return "dashboard/main";
    }

    /** 대시보드 데이터 (AJAX - 체계별/전체) */
    @GetMapping("/dashboardData.do")
    @ResponseBody
    public ApiResponse<Map<String,Object>> dashboardData(HttpSession session) {
        Map<String, Object> data = new HashMap<>();

        // 트랜잭션 현황
        data.put("txSummary",      monitoringService.getTxSummary());
        // 지연 현황
        data.put("delayStat",      monitoringService.getDelayStat());
        // 장애 등급 통계
        data.put("faultGradeStat", faultService.getFaultGradeStat());
        // 소요신청 상태 통계
        data.put("reqStatusStat",  reqService.getReqStatusStat());

        return ApiResponse.ok(data);
    }

    /** 체계별 연계현황 */
    @GetMapping("/sysLinkageStat.do")
    @ResponseBody
    public ApiResponse<Map<String,Object>> sysLinkageStat() {
        return ApiResponse.ok(monitoringService.getSysLinkageStat());
    }

    private FaultVO activeFilter() {
        FaultVO v = new FaultVO();
        v.setFaultStatusCd("OCCUR");
        return v;
    }

    private kr.go.portal.domain.requirement.vo.RequirementVO pendingReqFilter() {
        kr.go.portal.domain.requirement.vo.RequirementVO v =
            new kr.go.portal.domain.requirement.vo.RequirementVO();
        v.setProgStatusCd("SUBMIT");
        return v;
    }
}
