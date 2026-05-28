<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>연계 통합관리 포털 - 로그인</title>
    <style>
        *, *::before, *::after { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Malgun Gothic', '맑은 고딕', sans-serif;
            background: linear-gradient(135deg, #1a3a5c 0%, #0d2137 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .login-wrap {
            background: #fff;
            border-radius: 8px;
            box-shadow: 0 10px 40px rgba(0,0,0,0.3);
            width: 420px;
            padding: 48px 40px;
        }
        .login-logo {
            text-align: center;
            margin-bottom: 32px;
        }
        .login-logo h1 {
            font-size: 20px;
            color: #1a3a5c;
            font-weight: 700;
            line-height: 1.4;
        }
        .login-logo p {
            font-size: 13px;
            color: #666;
            margin-top: 6px;
        }
        .form-group {
            margin-bottom: 16px;
        }
        .form-group label {
            display: block;
            font-size: 13px;
            color: #333;
            margin-bottom: 6px;
            font-weight: 600;
        }
        .form-group input {
            width: 100%;
            height: 44px;
            border: 1px solid #ddd;
            border-radius: 4px;
            padding: 0 12px;
            font-size: 14px;
            transition: border-color .2s;
        }
        .form-group input:focus {
            outline: none;
            border-color: #1a3a5c;
        }
        .btn-login {
            width: 100%;
            height: 48px;
            background: #1a3a5c;
            color: #fff;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            font-weight: 700;
            cursor: pointer;
            margin-top: 8px;
            transition: background .2s;
        }
        .btn-login:hover { background: #0d2137; }
        .link-area {
            text-align: center;
            margin-top: 20px;
            font-size: 13px;
        }
        .link-area a {
            color: #1a3a5c;
            text-decoration: none;
            margin: 0 8px;
        }
        .link-area a:hover { text-decoration: underline; }
        .link-area span { color: #ccc; }
        .error-msg {
            background: #fff0f0;
            border: 1px solid #ffcccc;
            border-radius: 4px;
            padding: 10px 14px;
            font-size: 13px;
            color: #cc0000;
            margin-bottom: 16px;
        }
        .info-msg {
            background: #f0f7ff;
            border: 1px solid #b3d4ff;
            border-radius: 4px;
            padding: 10px 14px;
            font-size: 13px;
            color: #0055cc;
            margin-bottom: 16px;
        }
    </style>
</head>
<body>
<div class="login-wrap">
    <div class="login-logo">
        <h1>연계 통합관리 포털</h1>
        <p>Linkage Integration Management Portal</p>
    </div>

    <%-- 오류 메시지 --%>
    <c:if test="${not empty param.error}">
        <div class="error-msg">
            <c:choose>
                <c:when test="${param.error == 'IP_MISMATCH'}">
                    다른 IP에서의 접속이 감지되어 로그아웃 처리되었습니다.<br>
                    <c:if test="${not empty param.loginIp}">
                        (로그인IP: ${fn:escapeXml(param.loginIp)})
                    </c:if>
                </c:when>
                <c:when test="${param.error == 'LOCKED'}">계정이 잠겨있습니다. 관리자에게 문의하세요.</c:when>
                <c:when test="${param.error == 'DISABLED'}">사용이 중지된 계정입니다.</c:when>
                <c:when test="${not empty param.msg}">${fn:escapeXml(param.msg)}</c:when>
                <c:otherwise>아이디 또는 비밀번호를 확인해주세요.</c:otherwise>
            </c:choose>
        </div>
    </c:if>
    <c:if test="${param.expired == 'true'}">
        <div class="error-msg">다른 기기에서 로그인하여 세션이 만료되었습니다.</div>
    </c:if>
    <c:if test="${param.logout == 'true'}">
        <div class="info-msg">로그아웃 되었습니다.</div>
    </c:if>

    <form action="${pageContext.request.contextPath}/auth/login.do" method="post">
        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />

        <div class="form-group">
            <label for="userId">아이디</label>
            <input type="text" id="userId" name="userId" placeholder="아이디를 입력하세요"
                   autocomplete="username" value="${fn:escapeXml(param.userId)}">
        </div>
        <div class="form-group">
            <label for="userPwd">비밀번호</label>
            <input type="password" id="userPwd" name="userPwd" placeholder="비밀번호를 입력하세요"
                   autocomplete="current-password">
        </div>
        <button type="submit" class="btn-login">로그인</button>
    </form>

    <div class="link-area">
        <a href="${pageContext.request.contextPath}/user/findId.do">아이디 찾기</a>
        <span>|</span>
        <a href="${pageContext.request.contextPath}/user/findPwd.do">비밀번호 찾기</a>
        <span>|</span>
        <a href="${pageContext.request.contextPath}/user/registView.do">계정신청</a>
    </div>
</div>
</body>
</html>
