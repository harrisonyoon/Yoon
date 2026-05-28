package kr.go.portal.domain.monitoring.service;

import kr.go.portal.domain.monitoring.mapper.MonitoringMapper;
import kr.go.portal.domain.monitoring.vo.MonitoringVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

/**
 * 연계 모니터링 서비스
 * - 트랜잭션 추적, 연계구간 추적, 지연 현황, 재처리
 */
@Service
public class MonitoringService {

    @Autowired private MonitoringMapper monitoringMapper;

    /** 모니터링 목록 */
    public List<MonitoringVO> getMonitoringList(MonitoringVO vo) {
        return monitoringMapper.selectMonitoringList(vo);
    }

    public int getMonitoringListCnt(MonitoringVO vo) {
        return monitoringMapper.selectMonitoringListCnt(vo);
    }

    /** 트랜잭션 단건 (상세/추적) */
    public MonitoringVO getMonitoring(Long monitorNo) {
        return monitoringMapper.selectMonitoring(monitorNo);
    }

    /** TX ID로 연계구간 추적 */
    public List<MonitoringVO> getTxTrace(String txId) {
        return monitoringMapper.selectTxTrace(txId);
    }

    /** 오늘 전송 건수 */
    public int getTodayTxCnt() {
        return monitoringMapper.selectTodayTxCnt();
    }

    /** 트랜잭션 요약 (성공/실패/지연) */
    public Map<String,Object> getTxSummary() {
        return monitoringMapper.selectTxSummary();
    }

    /** 지연 통계 */
    public List<Map<String,Object>> getDelayStat() {
        return monitoringMapper.selectDelayStat();
    }

    /** 체계별 연계현황 */
    public Map<String,Object> getSysLinkageStat() {
        return monitoringMapper.selectSysLinkageStat();
    }

    /** 재처리 요청 */
    @Transactional
    public void reprocess(Long monitorNo, String loginId) {
        monitoringMapper.updateReprocess(monitorNo, loginId);
        // 실제 재처리 연동 로직은 ESB/MQ 연동 필요
    }

    /** 지연 현황 조회 (기준시간 초과 건) */
    public List<MonitoringVO> getDelayList(MonitoringVO vo) {
        return monitoringMapper.selectDelayList(vo);
    }
}
