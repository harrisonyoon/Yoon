package kr.go.portal.domain.user.vo;

import kr.go.portal.common.util.CommonVO;
import java.io.Serializable;

/**
 * 사용자 정보 VO
 */
public class UserVO extends CommonVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 사용자ID */
    private String userId;
    /** 사용자명 */
    private String userNm;
    /** 비밀번호 (암호화) */
    private String userPwd;
    /** 임시비밀번호 여부 */
    private String tmpPwdYn;
    /** 이메일 */
    private String email;
    /** 연락처 */
    private String telNo;
    /** 체계코드 */
    private String sysCd;
    /** 체계명 */
    private String sysNm;
    /** 권한코드 (ADMIN/USER/VIEWER) */
    private String rolecd;
    /** 사용여부 */
    private String useYn;
    /** 로그인 실패 횟수 */
    private int loginFailCnt;
    /** 계정잠금여부 */
    private String lockYn;
    /** 최근 로그인일시 */
    private String lastLoginDt;
    /** 최근 로그인 IP */
    private String lastLoginIp;
    /** 등록일시 */
    private String regDt;
    /** 등록자 */
    private String regId;
    /** 수정일시 */
    private String modDt;
    /** 수정자 */
    private String modId;

    // --- Getters / Setters ---
    public String getUserId()      { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserNm()      { return userNm; }
    public void setUserNm(String userNm) { this.userNm = userNm; }

    public String getUserPwd()     { return userPwd; }
    public void setUserPwd(String userPwd) { this.userPwd = userPwd; }

    public String getTmpPwdYn()    { return tmpPwdYn; }
    public void setTmpPwdYn(String tmpPwdYn) { this.tmpPwdYn = tmpPwdYn; }

    public String getEmail()       { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelNo()       { return telNo; }
    public void setTelNo(String telNo) { this.telNo = telNo; }

    public String getSysCd()       { return sysCd; }
    public void setSysCd(String sysCd) { this.sysCd = sysCd; }

    public String getSysNm()       { return sysNm; }
    public void setSysNm(String sysNm) { this.sysNm = sysNm; }

    public String getRolecd()      { return rolecd; }
    public void setRolecd(String rolecd) { this.rolecd = rolecd; }

    public String getUseYn()       { return useYn; }
    public void setUseYn(String useYn) { this.useYn = useYn; }

    public int getLoginFailCnt()   { return loginFailCnt; }
    public void setLoginFailCnt(int loginFailCnt) { this.loginFailCnt = loginFailCnt; }

    public String getLockYn()      { return lockYn; }
    public void setLockYn(String lockYn) { this.lockYn = lockYn; }

    public String getLastLoginDt() { return lastLoginDt; }
    public void setLastLoginDt(String lastLoginDt) { this.lastLoginDt = lastLoginDt; }

    public String getLastLoginIp() { return lastLoginIp; }
    public void setLastLoginIp(String lastLoginIp) { this.lastLoginIp = lastLoginIp; }

    public String getRegDt()       { return regDt; }
    public void setRegDt(String regDt) { this.regDt = regDt; }

    public String getRegId()       { return regId; }
    public void setRegId(String regId) { this.regId = regId; }

    public String getModDt()       { return modDt; }
    public void setModDt(String modDt) { this.modDt = modDt; }

    public String getModId()       { return modId; }
    public void setModId(String modId) { this.modId = modId; }
}
