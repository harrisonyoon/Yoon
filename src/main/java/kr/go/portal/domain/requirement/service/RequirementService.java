package kr.go.portal.domain.requirement.service;

import kr.go.portal.common.exception.BizException;
import kr.go.portal.domain.requirement.mapper.RequirementMapper;
import kr.go.portal.domain.requirement.vo.RequirementHistVO;
import kr.go.portal.domain.requirement.vo.RequirementVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Map;

/**
 * 연계소요 서비스
 * - 소요신청 전 주기 관리 (DRAFT → SUBMIT → REVIEW → APPROVE/REJECT → COMPLETE)
 */
@Service
public class RequirementService {

    private static final Logger log = LoggerFactory.getLogger(RequirementService.class);

    @Autowired private RequirementMapper reqMapper;

    public List<RequirementVO> getReqList(RequirementVO vo) {
        return reqMapper.selectReqList(vo);
    }

    public int getReqListCnt(RequirementVO vo) {
        return reqMapper.selectReqListCnt(vo);
    }

    public RequirementVO getReq(Long reqNo) {
        RequirementVO vo = reqMapper.selectReq(reqNo);
        if (vo == null) throw new BizException("REQ_NOT_FOUND", "소요신청 정보를 찾을 수 없습니다.");
        vo.setHistList(reqMapper.selectReqHistList(reqNo));
        return vo;
    }

    /** 소요신청 등록 (DRAFT 상태) */
    @Transactional
    public Long insertReq(RequirementVO vo, String loginId) {
        vo.setReqUserId(loginId);
        vo.setRegId(loginId);
        reqMapper.insertReq(vo);
        log.info("[ReqService] 소요신청 등록 - reqNo: {}", vo.getReqNo());
        return vo.getReqNo();
    }

    /** 소요신청 제출 (DRAFT → SUBMIT) */
    @Transactional
    public void submitReq(Long reqNo, String loginId) {
        changeStatus(reqNo, "DRAFT", "SUBMIT", "SUBMIT", null, loginId, loginId, null);
    }

    /** 소요신청 검토 (SUBMIT → REVIEW) */
    @Transactional
    public void reviewReq(Long reqNo, String memo, String loginId) {
        RequirementVO upd = new RequirementVO();
        upd.setReqNo(reqNo);
        upd.setProgStatusCd("REVIEW");
        upd.setReviewUserId(loginId);
        upd.setModId(loginId);
        reqMapper.updateReqStatus(upd);
        insertHist(reqNo, "SUBMIT", "REVIEW", "REVIEW", memo, loginId);
    }

    /** 소요신청 승인 (REVIEW → APPROVE) */
    @Transactional
    public void approveReq(Long reqNo, String memo, String loginId) {
        RequirementVO upd = new RequirementVO();
        upd.setReqNo(reqNo);
        upd.setProgStatusCd("APPROVE");
        upd.setApproveUserId(loginId);
        upd.setValidResultCd("PASS");
        upd.setValidMemo(memo);
        upd.setModId(loginId);
        reqMapper.updateReqStatus(upd);
        insertHist(reqNo, "REVIEW", "APPROVE", "APPROVE", memo, loginId);
    }

    /** 소요신청 반려 (REVIEW → REJECT) */
    @Transactional
    public void rejectReq(Long reqNo, String reason, String loginId) {
        RequirementVO upd = new RequirementVO();
        upd.setReqNo(reqNo);
        upd.setProgStatusCd("REJECT");
        upd.setApproveUserId(loginId);
        upd.setValidResultCd("FAIL");
        upd.setValidMemo(reason);
        upd.setModId(loginId);
        reqMapper.updateReqStatus(upd);
        insertHist(reqNo, "REVIEW", "REJECT", "REJECT", reason, loginId);
    }

    /** 신청정보 검증 */
    @Transactional
    public void validateReq(Long reqNo, String resultCd, String memo, String loginId) {
        RequirementVO upd = new RequirementVO();
        upd.setReqNo(reqNo);
        upd.setValidResultCd(resultCd);
        upd.setValidMemo(memo);
        upd.setModId(loginId);
        reqMapper.updateReqStatus(upd);
        insertHist(reqNo, null, null, "VALIDATE", memo, loginId);
    }

    public List<Map<String,Object>> getReqStatusStat() {
        return reqMapper.selectReqStatusStat();
    }

    private void changeStatus(Long reqNo, String prevStatus, String nextStatus,
                              String action, String validCd, String reviewerId,
                              String loginId, String memo) {
        RequirementVO upd = new RequirementVO();
        upd.setReqNo(reqNo);
        upd.setProgStatusCd(nextStatus);
        upd.setValidResultCd(validCd);
        upd.setReviewUserId(reviewerId);
        upd.setModId(loginId);
        reqMapper.updateReqStatus(upd);
        insertHist(reqNo, prevStatus, nextStatus, action, memo, loginId);
    }

    private void insertHist(Long reqNo, String prev, String next, String action,
                            String memo, String loginId) {
        RequirementHistVO hist = new RequirementHistVO();
        hist.setReqNo(reqNo);
        hist.setPrevStatusCd(prev);
        hist.setNextStatusCd(next);
        hist.setActionCd(action);
        hist.setMemo(memo);
        hist.setActionUserId(loginId);
        reqMapper.insertReqHist(hist);
    }
}
