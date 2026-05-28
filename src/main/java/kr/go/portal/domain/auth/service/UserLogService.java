package kr.go.portal.domain.auth.service;

import kr.go.portal.domain.auth.mapper.UserLogMapper;
import kr.go.portal.domain.auth.vo.UserLogVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 사용자 로그 서비스
 * - 로그인/로그아웃/IP 불일치/접근 로그 관리
 */
@Service
public class UserLogService {

    private static final Logger log = LoggerFactory.getLogger(UserLogService.class);

    @Autowired private UserLogMapper userLogMapper;

    /** 로그인 로그 기록 */
    @Transactional
    public void insertLoginLog(String userId, String ip, String result, String failReason) {
        UserLogVO vo = new UserLogVO();
        vo.setUserId(userId);
        vo.setLogTypeCd("LOGIN");
        vo.setClientIp(ip);
        vo.setResultCd(result);
        vo.setFailReason(failReason);
        userLogMapper.insertUserLog(vo);
    }

    /** IP 불일치 로그 기록 */
    @Transactional
    public void insertIpMismatchLog(String userId, String loginIp, String currentIp, String reqUri) {
        log.warn("[UserLogService] IP 불일치 로그 - userId: {}, loginIp: {}, currentIp: {}",
                userId, loginIp, currentIp);
        UserLogVO vo = new UserLogVO();
        vo.setUserId(userId);
        vo.setLogTypeCd("IP_MISMATCH");
        vo.setClientIp(currentIp);
        vo.setResultCd("BLOCK");
        vo.setFailReason("로그인IP(" + loginIp + ")와 접속IP(" + currentIp + ") 불일치 차단. URI: " + reqUri);
        userLogMapper.insertUserLog(vo);
    }

    /** 사용자 로그 목록 조회 (페이징) */
    public List<UserLogVO> getUserLogList(UserLogVO vo) {
        return userLogMapper.selectUserLogList(vo);
    }

    /** 사용자 로그 총 건수 */
    public int getUserLogListCnt(UserLogVO vo) {
        return userLogMapper.selectUserLogListCnt(vo);
    }

    /** 로그 상세 */
    public UserLogVO getUserLog(Long logNo) {
        return userLogMapper.selectUserLog(logNo);
    }
}
