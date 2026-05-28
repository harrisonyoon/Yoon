package kr.go.portal.domain.user.service;

import kr.go.portal.common.exception.BizException;
import kr.go.portal.common.util.CommonVO;
import kr.go.portal.domain.user.mapper.UserMapper;
import kr.go.portal.domain.user.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * 사용자 관리 서비스
 */
@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    private static final int MAX_LOGIN_FAIL = 5;

    @Autowired private UserMapper userMapper;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    /** 사용자 목록 조회 */
    public List<UserVO> getUserList(UserVO vo) {
        return userMapper.selectUserList(vo);
    }

    /** 사용자 총 건수 */
    public int getUserListCnt(UserVO vo) {
        return userMapper.selectUserListCnt(vo);
    }

    /** 사용자 단건 조회 */
    public UserVO getUser(String userId) {
        UserVO user = userMapper.selectUser(userId);
        if (user == null) throw new BizException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다.");
        return user;
    }

    /** 사용자 등록 */
    @Transactional
    public void insertUser(UserVO vo, String loginId) {
        // 중복 확인
        if (userMapper.selectUserIdDupChk(vo.getUserId()) > 0) {
            throw new BizException("DUP_USER_ID", "이미 사용 중인 아이디입니다.");
        }
        // 임시 비밀번호 생성 및 암호화
        String tmpPwd = generateTmpPassword();
        vo.setUserPwd(passwordEncoder.encode(tmpPwd));
        vo.setRegId(loginId);
        userMapper.insertUser(vo);
        log.info("[UserService] 사용자 등록 - userId: {}, 임시비밀번호: {}", vo.getUserId(), tmpPwd);
        // 실제 환경에서는 email로 임시비밀번호 발송
    }

    /** 사용자 수정 */
    @Transactional
    public void updateUser(UserVO vo, String loginId) {
        vo.setModId(loginId);
        int result = userMapper.updateUser(vo);
        if (result < 1) throw new BizException("UPDATE_FAIL", "사용자 수정에 실패했습니다.");
    }

    /** 사용자 삭제 */
    @Transactional
    public void deleteUser(String userId) {
        int result = userMapper.deleteUser(userId);
        if (result < 1) throw new BizException("DELETE_FAIL", "사용자 삭제에 실패했습니다.");
    }

    /** 비밀번호 변경 */
    @Transactional
    public void updatePassword(UserVO vo, String newPwd, String loginId) {
        UserVO user = userMapper.selectUserByIdForLogin(vo.getUserId());
        if (user == null) throw new BizException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다.");
        if (!passwordEncoder.matches(vo.getUserPwd(), user.getUserPwd())) {
            throw new BizException("PWD_MISMATCH", "현재 비밀번호가 일치하지 않습니다.");
        }
        vo.setUserPwd(passwordEncoder.encode(newPwd));
        vo.setModId(loginId);
        userMapper.updatePassword(vo);
    }

    /** 임시비밀번호 발급 */
    @Transactional
    public String issueTmpPassword(String userId) {
        UserVO user = userMapper.selectUser(userId);
        if (user == null) throw new BizException("USER_NOT_FOUND", "사용자를 찾을 수 없습니다.");
        String tmpPwd = generateTmpPassword();
        UserVO vo = new UserVO();
        vo.setUserId(userId);
        vo.setUserPwd(passwordEncoder.encode(tmpPwd));
        userMapper.updateTmpPassword(vo);
        log.info("[UserService] 임시비밀번호 발급 - userId: {}", userId);
        return tmpPwd;
    }

    /** 아이디 찾기 */
    public String findUserId(UserVO vo) {
        String userId = userMapper.selectFindUserId(vo);
        if (userId == null || userId.isEmpty()) {
            throw new BizException("USER_NOT_FOUND", "입력하신 정보와 일치하는 아이디가 없습니다.");
        }
        return userId;
    }

    /** 임시 비밀번호 생성 (8자리 영숫자) */
    private String generateTmpPassword() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 8).toUpperCase();
    }
}
