package kr.go.portal.domain.monitoring.controller;

import kr.go.portal.common.util.ApiResponse;
import kr.go.portal.domain.monitoring.service.MonitoringService;
import kr.go.portal.domain.monitoring.vo.MonitoringVO;
import kr.go.portal.domain.user.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

/**
 * 연계 모니터링 컨트롤러
 * - 트랜잭션 목록, TX추적, 지연현황, 재처리
 */
@Controller
@RequestMapping("/monitoring")
public class MonitoringController {

    @Autowired private MonitoringService monitoringService;

    /** 모니터링 목록 화면 */
    @GetMapping("/listView.do")
    public String listView(MonitoringVO vo, ModelMap model) {
        model.addAttribute("list",     monitoringService.getMonitoringList(vo));
        model.addAttribute("totalCnt", monitoringService.getMonitoringListCnt(vo));
        model.addAttribute("searchVO", vo);
        return "monitoring/list";
    }

    /** 모니터링 목록 (AJAX) */
    @GetMapping("/list.do")
    @ResponseBody
    public ApiResponse<List<MonitoringVO>> list(MonitoringVO vo) {
        return ApiResponse.ok(
            monitoringService.getMonitoringList(vo),
            monitoringService.getMonitoringListCnt(vo)
        );
    }

    /** 상세 화면 */
    @GetMapping("/detailView.do")
    public String detailView(@RequestParam Long monitorNo, ModelMap model) {
        model.addAttribute("monitorVO", monitoringService.getMonitoring(monitorNo));
        return "monitoring/detail";
    }

    /** TX 추적 화면 */
    @GetMapping("/traceView.do")
    public String traceView(@RequestParam String txId, ModelMap model) {
        model.addAttribute("txId",    txId);
        model.addAttribute("traceList", monitoringService.getTxTrace(txId));
        return "monitoring/trace";
    }

    /** TX 추적 데이터 (AJAX) */
    @GetMapping("/trace.do")
    @ResponseBody
    public ApiResponse<List<MonitoringVO>> trace(@RequestParam String txId) {
        return ApiResponse.ok(monitoringService.getTxTrace(txId));
    }

    /** 지연 현황 화면 */
    @GetMapping("/delayView.do")
    public String delayView(MonitoringVO vo, ModelMap model) {
        model.addAttribute("list",     monitoringService.getDelayList(vo));
        model.addAttribute("totalCnt", monitoringService.getMonitoringListCnt(vo));
        return "monitoring/delay";
    }

    /** 재처리 요청 */
    @PostMapping("/reprocess.do")
    @ResponseBody
    public ApiResponse<Void> reprocess(@RequestParam Long monitorNo, HttpSession session) {
        UserVO loginUser = (UserVO) session.getAttribute("loginUser");
        monitoringService.reprocess(monitorNo, loginUser.getUserId());
        return ApiResponse.ok(null);
    }

    /** TX 요약 통계 (AJAX) */
    @GetMapping("/txSummary.do")
    @ResponseBody
    public ApiResponse<java.util.Map<String,Object>> txSummary() {
        return ApiResponse.ok(monitoringService.getTxSummary());
    }
}
