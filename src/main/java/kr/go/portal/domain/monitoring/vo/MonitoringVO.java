// ============================================================
// MonitoringVO.java
// ============================================================
package kr.go.portal.domain.monitoring.vo;

import kr.go.portal.common.util.CommonVO;
import java.io.Serializable;

/**
 * 연계 모니터링 VO (트랜잭션, 연계구간 추적)
 */
public class MonitoringVO extends CommonVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long   monitorNo;
    private String sysCd;
    private String sysNm;
    private String linkageCd;      // 연계코드
    private String linkageNm;      // 연계명
    private String txId;           // 트랜잭션ID
    private String reqDt;          // 요청일시
    private String resDt;          // 응답일시
    private Long   elapsedMs;      // 소요시간(ms)
    private String statusCd;       // 상태코드 (SUCCESS/FAIL/DELAY/PROCESS)
    private String statusNm;
    private String sendSize;       // 전송량
    private String srcSysCd;       // 송신체계
    private String tgtSysCd;       // 수신체계
    private String errMsg;         // 오류메시지
    private String reprocessYn;    // 재처리여부
    private String reprocessDt;    // 재처리일시
    private String regDt;

    public Long   getMonitorNo()          { return monitorNo; }
    public void   setMonitorNo(Long v)    { this.monitorNo = v; }
    public String getSysCd()              { return sysCd; }
    public void   setSysCd(String v)      { this.sysCd = v; }
    public String getSysNm()              { return sysNm; }
    public void   setSysNm(String v)      { this.sysNm = v; }
    public String getLinkageCd()          { return linkageCd; }
    public void   setLinkageCd(String v)  { this.linkageCd = v; }
    public String getLinkageNm()          { return linkageNm; }
    public void   setLinkageNm(String v)  { this.linkageNm = v; }
    public String getTxId()               { return txId; }
    public void   setTxId(String v)       { this.txId = v; }
    public String getReqDt()              { return reqDt; }
    public void   setReqDt(String v)      { this.reqDt = v; }
    public String getResDt()              { return resDt; }
    public void   setResDt(String v)      { this.resDt = v; }
    public Long   getElapsedMs()          { return elapsedMs; }
    public void   setElapsedMs(Long v)    { this.elapsedMs = v; }
    public String getStatusCd()           { return statusCd; }
    public void   setStatusCd(String v)   { this.statusCd = v; }
    public String getStatusNm()           { return statusNm; }
    public void   setStatusNm(String v)   { this.statusNm = v; }
    public String getSendSize()           { return sendSize; }
    public void   setSendSize(String v)   { this.sendSize = v; }
    public String getSrcSysCd()           { return srcSysCd; }
    public void   setSrcSysCd(String v)   { this.srcSysCd = v; }
    public String getTgtSysCd()           { return tgtSysCd; }
    public void   setTgtSysCd(String v)   { this.tgtSysCd = v; }
    public String getErrMsg()             { return errMsg; }
    public void   setErrMsg(String v)     { this.errMsg = v; }
    public String getReprocessYn()        { return reprocessYn; }
    public void   setReprocessYn(String v){ this.reprocessYn = v; }
    public String getReprocessDt()        { return reprocessDt; }
    public void   setReprocessDt(String v){ this.reprocessDt = v; }
    public String getRegDt()              { return regDt; }
    public void   setRegDt(String v)      { this.regDt = v; }
}
