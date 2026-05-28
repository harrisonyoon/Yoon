package kr.go.portal.domain.fault.service;

import kr.go.portal.common.exception.BizException;
import kr.go.portal.domain.fault.mapper.FaultMapper;
import kr.go.portal.domain.fault.vo.FaultVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

/**
 * 장애 관리 서비스
 */
@Service
public class FaultService {

    private static final Logger log = LoggerFactory.getLogger(FaultService.class);

    @Autowired private FaultMapper faultMapper;

    public List<FaultVO> getFaultList(FaultVO vo) {
        return faultMapper.selectFaultList(vo);
    }

    public int getFaultListCnt(FaultVO vo) {
        return faultMapper.selectFaultListCnt(vo);
    }

    public FaultVO getFault(Long faultNo) {
        FaultVO vo = faultMapper.selectFault(faultNo);
        if (vo == null) throw new BizException("FAULT_NOT_FOUND", "장애 정보를 찾을 수 없습니다.");
        return vo;
    }

    /** 장애 등록 */
    @Transactional
    public Long insertFault(FaultVO vo, String loginId) {
        vo.setRegId(loginId);
        faultMapper.insertFault(vo);
        log.info("[FaultService] 장애 등록 - faultNo: {}, grade: {}", vo.getFaultNo(), vo.getFaultGradeCd());
        return vo.getFaultNo();
    }

    /** 장애 수정 */
    @Transactional
    public void updateFault(FaultVO vo, String loginId) {
        vo.setModId(loginId);
        faultMapper.updateFault(vo);
    }

    /** 장애 상태 변경 */
    @Transactional
    public void updateFaultStatus(Long faultNo, String statusCd, String actionCont, String loginId) {
        FaultVO vo = new FaultVO();
        vo.setFaultNo(faultNo);
        vo.setFaultStatusCd(statusCd);
        vo.setActionCont(actionCont);
        vo.setModId(loginId);
        faultMapper.updateFaultStatus(vo);
        log.info("[FaultService] 장애상태 변경 - faultNo: {}, status: {}", faultNo, statusCd);
    }

    /** 장애 통지 처리 */
    @Transactional
    public void notifyFault(Long faultNo, String loginId) {
        FaultVO vo = new FaultVO();
        vo.setFaultNo(faultNo);
        vo.setModId(loginId);
        faultMapper.updateFaultNotify(vo);
        log.info("[FaultService] 장애 통지 - faultNo: {}", faultNo);
        // 실제로는 메일/SMS 발송 로직 추가
    }

    /** 장애 보고 등록 */
    @Transactional
    public void reportFault(Long faultNo, String reportCont, String loginId) {
        FaultVO vo = new FaultVO();
        vo.setFaultNo(faultNo);
        vo.setReportCont(reportCont);
        vo.setModId(loginId);
        faultMapper.updateFaultReport(vo);
    }

    public List<Map<String,Object>> getFaultGradeStat() {
        return faultMapper.selectFaultGradeStat();
    }

    public List<Map<String,Object>> getFaultMonthStat(int months) {
        Map<String,String> param = new java.util.HashMap<>();
        param.put("months", String.valueOf(months));
        return faultMapper.selectFaultMonthStat(param);
    }
}
