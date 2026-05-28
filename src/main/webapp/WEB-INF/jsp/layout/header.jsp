<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <meta name="_csrf" content="${_csrf.token}"/>
    <meta name="_csrf_header" content="${_csrf.headerName}"/>
    <title>${pageTitle != null ? pageTitle : '연계 통합관리 포털'}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/common.css">
    <script src="https://code.jquery.com/jquery-3.6.4.min.js"></script>
</head>
<body>

<!-- 전체 래퍼 -->
<div id="wrap">

<!-- 헤더 -->
<header id="header">
    <div class="header-inner">
        <h1 class="logo">
            <a href="${pageContext.request.contextPath}/portal/main.do">
                연계 통합관리 포털
            </a>
        </h1>
        <div class="header-user">
            <sec:authentication property="principal.userNm" var="loginUserNm" />
            <span class="user-nm"><c:out value="${loginUserNm}" /> 님</span>
            <a href="${pageContext.request.contextPath}/auth/changePwdView.do" class="btn-sm">비밀번호 변경</a>
            <a href="${pageContext.request.contextPath}/auth/logout.do"
               onclick="return confirm('로그아웃 하시겠습니까?');"
               class="btn-sm btn-logout">로그아웃</a>
        </div>
    </div>
</header>

<!-- GNB 메뉴 -->
<nav id="gnb">
    <ul class="gnb-list">
        <li><a href="${pageContext.request.contextPath}/portal/main.do">대시보드</a></li>
        <li class="has-sub">
            <a href="#">연계 소요관리</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/requirement/listView.do">소요신청 목록</a></li>
                <li><a href="${pageContext.request.contextPath}/requirement/registView.do">소요신청 등록</a></li>
                <li><a href="${pageContext.request.contextPath}/standard/listView.do">연계 표준관리</a></li>
            </ul>
        </li>
        <li class="has-sub">
            <a href="#">통제문서 관리</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/document/listView.do">문서 목록</a></li>
                <li><a href="${pageContext.request.contextPath}/document/registView.do">문서 등록</a></li>
            </ul>
        </li>
        <li class="has-sub">
            <a href="#">모니터링</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/monitoring/listView.do">연계 현황</a></li>
                <li><a href="${pageContext.request.contextPath}/monitoring/delayView.do">지연 현황</a></li>
            </ul>
        </li>
        <li class="has-sub">
            <a href="#">장애 관리</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/fault/listView.do">장애 목록</a></li>
                <li><a href="${pageContext.request.contextPath}/fault/registView.do">장애 등록</a></li>
            </ul>
        </li>
        <li class="has-sub">
            <a href="#">연계 테스트</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/test/listView.do">테스트 목록</a></li>
            </ul>
        </li>
        <li class="has-sub">
            <a href="#">통계/분석</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/statistics/reqStat.do">소요신청 통계</a></li>
                <li><a href="${pageContext.request.contextPath}/statistics/faultStat.do">장애 통계</a></li>
                <li><a href="${pageContext.request.contextPath}/statistics/txStat.do">전송량 통계</a></li>
            </ul>
        </li>
        <sec:authorize access="hasRole('ADMIN')">
        <li class="has-sub">
            <a href="#">시스템 관리</a>
            <ul class="sub-menu">
                <li><a href="${pageContext.request.contextPath}/user/listView.do">사용자 관리</a></li>
                <li><a href="${pageContext.request.contextPath}/code/listView.do">코드 관리</a></li>
                <li><a href="${pageContext.request.contextPath}/auth/logListView.do">접속 로그</a></li>
                <li><a href="${pageContext.request.contextPath}/notice/listView.do">공지사항</a></li>
            </ul>
        </li>
        </sec:authorize>
    </ul>
</nav>

<!-- 컨텐츠 영역 시작 -->
<div id="content">
