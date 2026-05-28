package kr.go.portal.domain.requirement.mapper;

import kr.go.portal.domain.requirement.vo.RequirementHistVO;
import kr.go.portal.domain.requirement.vo.RequirementVO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

/**
 * 연계소요 Mapper
 */
@Mapper
public interface RequirementMapper {
    List<RequirementVO>    selectReqList(RequirementVO vo);
    int                    selectReqListCnt(RequirementVO vo);
    RequirementVO          selectReq(Long reqNo);
    List<RequirementHistVO> selectReqHistList(Long reqNo);
    int                    insertReq(RequirementVO vo);
    int                    updateReqStatus(RequirementVO vo);
    int                    insertReqHist(RequirementHistVO vo);
    List<Map<String,Object>> selectReqStatusStat();
}
