package kr.go.portal.domain.requirement.vo;

import kr.go.portal.common.util.CommonVO;
import java.io.Serializable;
import java.util.List;

/**
 * 연계소요 신청 VO
 */
public class RequirementVO extends CommonVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 소요신청번호 (SEQ) */
    private Long   reqNo;
    /** 신청구분코드 (NEW/MOD/DEL) */
    private String reqTypeCd;
    /** 신청구분명 */
    private String reqTypeNm;
    /** 신청제목 */
    private String reqTitle;
    /** 신청내용 */
    private String reqCont;
    /** 신청 체계코드 */
    private String reqSysCd;
    /** 신청 체계명 */
    private String reqSysNm;
    /** 연계대상 체계코드 */
    private String tgtSysCd;
    /** 연계대상 체계명 */
    private String tgtSysNm;
    /** 진행상태코드 (DRAFT/SUBMIT/REVIEW/APPROVE/REJECT/COMPLETE) */
    private String progStatusCd;
    /** 진행상태명 */
    private String progStatusNm;
    /** 우선순위코드 (HIGH/MID/LOW) */
    private String priorityCd;
    /** 우선순위명 */
    private String priorityNm;
    /** 요청일정 */
    private String reqScheduleDt;
    /** 검증결과코드 */
    private String validResultCd;
    /** 검증결과 메모 */
    private String validMemo;
    /** 신청자ID */
    private String reqUserId;
    /** 신청자명 */
    private String reqUserNm;
    /** 신청일시 */
    private String reqDt;
    /** 검토자ID */
    private String reviewUserId;
    /** 검토일시 */
    private String reviewDt;
    /** 승인자ID */
    private String approveUserId;
    /** 승인일시 */
    private String approveDt;
    /** 등록일시 */
    private String regDt;
    /** 등록자 */
    private String regId;
    /** 수정일시 */
    private String modDt;
    /** 수정자 */
    private String modId;

    /** 진행이력 목록 */
    private List<RequirementHistVO> histList;

    // Getters / Setters
    public Long   getReqNo()            { return reqNo; }
    public void   setReqNo(Long reqNo)  { this.reqNo = reqNo; }
    public String getReqTypeCd()        { return reqTypeCd; }
    public void   setReqTypeCd(String v){ this.reqTypeCd = v; }
    public String getReqTypeNm()        { return reqTypeNm; }
    public void   setReqTypeNm(String v){ this.reqTypeNm = v; }
    public String getReqTitle()         { return reqTitle; }
    public void   setReqTitle(String v) { this.reqTitle = v; }
    public String getReqCont()          { return reqCont; }
    public void   setReqCont(String v)  { this.reqCont = v; }
    public String getReqSysCd()         { return reqSysCd; }
    public void   setReqSysCd(String v) { this.reqSysCd = v; }
    public String getReqSysNm()         { return reqSysNm; }
    public void   setReqSysNm(String v) { this.reqSysNm = v; }
    public String getTgtSysCd()         { return tgtSysCd; }
    public void   setTgtSysCd(String v) { this.tgtSysCd = v; }
    public String getTgtSysNm()         { return tgtSysNm; }
    public void   setTgtSysNm(String v) { this.tgtSysNm = v; }
    public String getProgStatusCd()     { return progStatusCd; }
    public void   setProgStatusCd(String v){ this.progStatusCd = v; }
    public String getProgStatusNm()     { return progStatusNm; }
    public void   setProgStatusNm(String v){ this.progStatusNm = v; }
    public String getPriorityCd()       { return priorityCd; }
    public void   setPriorityCd(String v){ this.priorityCd = v; }
    public String getPriorityNm()       { return priorityNm; }
    public void   setPriorityNm(String v){ this.priorityNm = v; }
    public String getReqScheduleDt()    { return reqScheduleDt; }
    public void   setReqScheduleDt(String v){ this.reqScheduleDt = v; }
    public String getValidResultCd()    { return validResultCd; }
    public void   setValidResultCd(String v){ this.validResultCd = v; }
    public String getValidMemo()        { return validMemo; }
    public void   setValidMemo(String v){ this.validMemo = v; }
    public String getReqUserId()        { return reqUserId; }
    public void   setReqUserId(String v){ this.reqUserId = v; }
    public String getReqUserNm()        { return reqUserNm; }
    public void   setReqUserNm(String v){ this.reqUserNm = v; }
    public String getReqDt()            { return reqDt; }
    public void   setReqDt(String v)    { this.reqDt = v; }
    public String getReviewUserId()     { return reviewUserId; }
    public void   setReviewUserId(String v){ this.reviewUserId = v; }
    public String getReviewDt()         { return reviewDt; }
    public void   setReviewDt(String v) { this.reviewDt = v; }
    public String getApproveUserId()    { return approveUserId; }
    public void   setApproveUserId(String v){ this.approveUserId = v; }
    public String getApproveDt()        { return approveDt; }
    public void   setApproveDt(String v){ this.approveDt = v; }
    public String getRegDt()            { return regDt; }
    public void   setRegDt(String v)    { this.regDt = v; }
    public String getRegId()            { return regId; }
    public void   setRegId(String v)    { this.regId = v; }
    public String getModDt()            { return modDt; }
    public void   setModDt(String v)    { this.modDt = v; }
    public String getModId()            { return modId; }
    public void   setModId(String v)    { this.modId = v; }
    public List<RequirementHistVO> getHistList() { return histList; }
    public void setHistList(List<RequirementHistVO> v){ this.histList = v; }
}
