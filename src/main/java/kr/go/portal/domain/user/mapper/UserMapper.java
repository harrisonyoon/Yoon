package kr.go.portal.domain.user.mapper;

import kr.go.portal.domain.user.vo.UserVO;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

/**
 * 사용자 관리 Mapper
 */
@Mapper
public interface UserMapper {

    /** 사용자 목록 조회 (페이징) */
    List<UserVO> selectUserList(UserVO vo);

    /** 사용자 총 건수 */
    int selectUserListCnt(UserVO vo);

    /** 사용자 단건 조회 */
    UserVO selectUser(String userId);

    /** ID로 사용자 조회 (로그인용) */
    UserVO selectUserByIdForLogin(String userId);

    /** 사용자 등록 */
    int insertUser(UserVO vo);

    /** 사용자 수정 */
    int updateUser(UserVO vo);

    /** 사용자 삭제 */
    int deleteUser(String userId);

    /** 비밀번호 변경 */
    int updatePassword(UserVO vo);

    /** 임시비밀번호 발급 */
    int updateTmpPassword(UserVO vo);

    /** 로그인 성공 처리 (실패횟수 초기화, 마지막 로그인 정보 업데이트) */
    int updateLoginSuccess(UserVO vo);

    /** 로그인 실패 처리 (실패횟수 증가) */
    int updateLoginFail(String userId);

    /** 계정 잠금 처리 */
    int updateAccountLock(String userId);

    /** 사용자ID 중복 확인 */
    int selectUserIdDupChk(String userId);

    /** 아이디 찾기 (이름 + 이메일) */
    String selectFindUserId(UserVO vo);
}
