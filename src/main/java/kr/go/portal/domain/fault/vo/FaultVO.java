package kr.go.portal.domain.fault.vo;

import kr.go.portal.common.util.CommonVO;
import java.io.Serializable;

/**
 * 장애 관리 VO
 */
public class FaultVO extends CommonVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long   faultNo;
    private String sysCd;
    private String sysNm;
    private String linkageCd;
    private String linkageNm;
    private String faultTypeCd;    // 장애유형
    private String faultTypeNm;
    private String faultTitle;     // 장애제목
    private String faultCont;      // 장애내용
    private String faultGradeCd;   // 장애등급 (CRITICAL/HIGH/MID/LOW)
    private String faultGradeNm;
    private String faultStatusCd;  // 장애상태 (OCCUR/PROCESS/RESOLVE/CLOSE)
    private String faultStatusNm;
    private String occurDt;        // 발생일시
    private String detectDt;       // 감지일시
    private String resolveDt;      // 복구일시
    private Long   downTimeMin;    // 다운타임(분)
    private String notifyYn;       // 통지여부
    private String notifyDt;       // 통지일시
    private String actionCont;     // 조치내용
    private String reportCont;     // 보고내용
    private String reportYn;       // 보고여부
    private String reportDt;       // 보고일시
    private String regDt;
    private String regId;
    private String modDt;
    private String modId;

    public Long   getFaultNo()            { return faultNo; }
    public void   setFaultNo(Long v)      { this.faultNo = v; }
    public String getSysCd()              { return sysCd; }
    public void   setSysCd(String v)      { this.sysCd = v; }
    public String getSysNm()              { return sysNm; }
    public void   setSysNm(String v)      { this.sysNm = v; }
    public String getLinkageCd()          { return linkageCd; }
    public void   setLinkageCd(String v)  { this.linkageCd = v; }
    public String getLinkageNm()          { return linkageNm; }
    public void   setLinkageNm(String v)  { this.linkageNm = v; }
    public String getFaultTypeCd()        { return faultTypeCd; }
    public void   setFaultTypeCd(String v){ this.faultTypeCd = v; }
    public String getFaultTypeNm()        { return faultTypeNm; }
    public void   setFaultTypeNm(String v){ this.faultTypeNm = v; }
    public String getFaultTitle()         { return faultTitle; }
    public void   setFaultTitle(String v) { this.faultTitle = v; }
    public String getFaultCont()          { return faultCont; }
    public void   setFaultCont(String v)  { this.faultCont = v; }
    public String getFaultGradeCd()       { return faultGradeCd; }
    public void   setFaultGradeCd(String v){ this.faultGradeCd = v; }
    public String getFaultGradeNm()       { return faultGradeNm; }
    public void   setFaultGradeNm(String v){ this.faultGradeNm = v; }
    public String getFaultStatusCd()      { return faultStatusCd; }
    public void   setFaultStatusCd(String v){ this.faultStatusCd = v; }
    public String getFaultStatusNm()      { return faultStatusNm; }
    public void   setFaultStatusNm(String v){ this.faultStatusNm = v; }
    public String getOccurDt()            { return occurDt; }
    public void   setOccurDt(String v)    { this.occurDt = v; }
    public String getDetectDt()           { return detectDt; }
    public void   setDetectDt(String v)   { this.detectDt = v; }
    public String getResolveDt()          { return resolveDt; }
    public void   setResolveDt(String v)  { this.resolveDt = v; }
    public Long   getDownTimeMin()        { return downTimeMin; }
    public void   setDownTimeMin(Long v)  { this.downTimeMin = v; }
    public String getNotifyYn()           { return notifyYn; }
    public void   setNotifyYn(String v)   { this.notifyYn = v; }
    public String getNotifyDt()           { return notifyDt; }
    public void   setNotifyDt(String v)   { this.notifyDt = v; }
    public String getActionCont()         { return actionCont; }
    public void   setActionCont(String v) { this.actionCont = v; }
    public String getReportCont()         { return reportCont; }
    public void   setReportCont(String v) { this.reportCont = v; }
    public String getReportYn()           { return reportYn; }
    public void   setReportYn(String v)   { this.reportYn = v; }
    public String getReportDt()           { return reportDt; }
    public void   setReportDt(String v)   { this.reportDt = v; }
    public String getRegDt()              { return regDt; }
    public void   setRegDt(String v)      { this.regDt = v; }
    public String getRegId()              { return regId; }
    public void   setRegId(String v)      { this.regId = v; }
    public String getModDt()              { return modDt; }
    public void   setModDt(String v)      { this.modDt = v; }
    public String getModId()              { return modId; }
    public void   setModId(String v)      { this.modId = v; }
}
