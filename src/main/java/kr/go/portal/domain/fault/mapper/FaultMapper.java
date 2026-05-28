package kr.go.portal.domain.fault.mapper;

import kr.go.portal.domain.fault.vo.FaultVO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

/**
 * 장애 관리 Mapper
 */
@Mapper
public interface FaultMapper {
    List<FaultVO>          selectFaultList(FaultVO vo);
    int                    selectFaultListCnt(FaultVO vo);
    FaultVO                selectFault(Long faultNo);
    int                    insertFault(FaultVO vo);
    int                    updateFault(FaultVO vo);
    int                    updateFaultStatus(FaultVO vo);
    int                    updateFaultNotify(FaultVO vo);
    int                    updateFaultReport(FaultVO vo);
    List<Map<String,Object>> selectFaultGradeStat();
    List<Map<String,Object>> selectFaultMonthStat(Map<String,String> param);
    List<Map<String,Object>> selectFaultDownTimeStat(Map<String,String> param);
}
