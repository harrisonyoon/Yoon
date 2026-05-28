package kr.go.portal.domain.monitoring.mapper;

import kr.go.portal.domain.monitoring.vo.MonitoringVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;
import java.util.Map;

@Mapper
public interface MonitoringMapper {
    List<MonitoringVO>       selectMonitoringList(MonitoringVO vo);
    int                      selectMonitoringListCnt(MonitoringVO vo);
    MonitoringVO             selectMonitoring(Long monitorNo);
    List<MonitoringVO>       selectTxTrace(String txId);
    int                      selectTodayTxCnt();
    Map<String,Object>       selectTxSummary();
    List<Map<String,Object>> selectDelayStat();
    Map<String,Object>       selectSysLinkageStat();
    int                      updateReprocess(@Param("monitorNo") Long monitorNo,
                                             @Param("loginId")   String loginId);
    List<MonitoringVO>       selectDelayList(MonitoringVO vo);
}
