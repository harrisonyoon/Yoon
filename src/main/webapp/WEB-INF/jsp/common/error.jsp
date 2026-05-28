<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<!DOCTYPE html>
<html lang="ko">
<head>
<meta charset="UTF-8">
<title>오류 - 연계 통합관리 포털</title>
<style>
body { font-family: 'Malgun Gothic', sans-serif; background: #f4f6f9; display: flex; align-items: center; justify-content: center; height: 100vh; }
.err-box { background: #fff; border-radius: 8px; padding: 48px 56px; text-align: center; box-shadow: 0 4px 20px rgba(0,0,0,.1); }
.err-code { font-size: 64px; font-weight: 800; color: #1a3a5c; }
.err-msg  { font-size: 16px; color: #666; margin: 12px 0 24px; }
.err-btn  { display: inline-block; padding: 10px 28px; background: #1a3a5c; color: #fff; border-radius: 4px; text-decoration: none; font-size: 14px; }
</style>
</head>
<body>
<div class="err-box">
    <div class="err-code">ERROR</div>
    <p class="err-msg">${not empty errorMessage ? errorMessage : '오류가 발생했습니다.'}</p>
    <a href="javascript:history.back()" class="err-btn">이전 페이지</a>
    &nbsp;
    <a href="/linkage-portal/portal/main.do" class="err-btn" style="background:#666;">대시보드</a>
</div>
</body>
</html>
