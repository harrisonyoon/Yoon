package kr.go.portal.domain.auth.vo;

import kr.go.portal.common.util.CommonVO;
import java.io.Serializable;

/**
 * 사용자 로그 VO
 */
public class UserLogVO extends CommonVO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long   logNo;
    private String userId;
    private String userNm;
    private String logTypeCd;   // LOGIN/LOGOUT/IP_MISMATCH/ACCESS
    private String logTypeNm;
    private String clientIp;
    private String resultCd;    // SUCCESS/FAIL/BLOCK
    private String failReason;
    private String logDt;

    public Long   getLogNo()          { return logNo; }
    public void   setLogNo(Long v)    { this.logNo = v; }
    public String getUserId()         { return userId; }
    public void   setUserId(String v) { this.userId = v; }
    public String getUserNm()         { return userNm; }
    public void   setUserNm(String v) { this.userNm = v; }
    public String getLogTypeCd()      { return logTypeCd; }
    public void   setLogTypeCd(String v){ this.logTypeCd = v; }
    public String getLogTypeNm()      { return logTypeNm; }
    public void   setLogTypeNm(String v){ this.logTypeNm = v; }
    public String getClientIp()       { return clientIp; }
    public void   setClientIp(String v){ this.clientIp = v; }
    public String getResultCd()       { return resultCd; }
    public void   setResultCd(String v){ this.resultCd = v; }
    public String getFailReason()     { return failReason; }
    public void   setFailReason(String v){ this.failReason = v; }
    public String getLogDt()          { return logDt; }
    public void   setLogDt(String v)  { this.logDt = v; }
}
