package kr.go.portal.domain.requirement.vo;

import java.io.Serializable;

/**
 * 연계소요 진행 이력 VO
 */
public class RequirementHistVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long   histNo;
    private Long   reqNo;
    private String prevStatusCd;
    private String prevStatusNm;
    private String nextStatusCd;
    private String nextStatusNm;
    private String actionCd;
    private String actionNm;
    private String memo;
    private String actionUserId;
    private String actionUserNm;
    private String actionDt;

    public Long   getHistNo()           { return histNo; }
    public void   setHistNo(Long v)     { this.histNo = v; }
    public Long   getReqNo()            { return reqNo; }
    public void   setReqNo(Long v)      { this.reqNo = v; }
    public String getPrevStatusCd()     { return prevStatusCd; }
    public void   setPrevStatusCd(String v){ this.prevStatusCd = v; }
    public String getPrevStatusNm()     { return prevStatusNm; }
    public void   setPrevStatusNm(String v){ this.prevStatusNm = v; }
    public String getNextStatusCd()     { return nextStatusCd; }
    public void   setNextStatusCd(String v){ this.nextStatusCd = v; }
    public String getNextStatusNm()     { return nextStatusNm; }
    public void   setNextStatusNm(String v){ this.nextStatusNm = v; }
    public String getActionCd()         { return actionCd; }
    public void   setActionCd(String v) { this.actionCd = v; }
    public String getActionNm()         { return actionNm; }
    public void   setActionNm(String v) { this.actionNm = v; }
    public String getMemo()             { return memo; }
    public void   setMemo(String v)     { this.memo = v; }
    public String getActionUserId()     { return actionUserId; }
    public void   setActionUserId(String v){ this.actionUserId = v; }
    public String getActionUserNm()     { return actionUserNm; }
    public void   setActionUserNm(String v){ this.actionUserNm = v; }
    public String getActionDt()         { return actionDt; }
    public void   setActionDt(String v) { this.actionDt = v; }
}
