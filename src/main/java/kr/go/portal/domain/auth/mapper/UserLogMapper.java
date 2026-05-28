package kr.go.portal.domain.auth.mapper;

import kr.go.portal.domain.auth.vo.UserLogVO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface UserLogMapper {
    int insertUserLog(UserLogVO vo);
    List<UserLogVO> selectUserLogList(UserLogVO vo);
    int selectUserLogListCnt(UserLogVO vo);
    UserLogVO selectUserLog(Long logNo);
}
