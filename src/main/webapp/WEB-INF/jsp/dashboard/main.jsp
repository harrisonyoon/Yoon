<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="대시보드" />
<%@ include file="/WEB-INF/jsp/layout/header.jsp" %>
<script>var CTX = '${pageContext.request.contextPath}';</script>

<style>
.stat-row { display: grid; grid-template-columns: repeat(4,1fr); gap: 16px; margin-bottom: 20px; }
.stat-card { background: #fff; border-radius: 8px; border: 1px solid #dde1e7; padding: 22px 24px; display: flex; flex-direction: column; gap: 6px; }
.stat-card .sc-label { font-size: 13px; color: #666; }
.stat-card .sc-val   { font-size: 34px; font-weight: 800; line-height: 1.1; }
.stat-card .sc-sub   { font-size: 12px; color: #999; }
.sc-primary  .sc-val { color: #1a3a5c; }
.sc-success  .sc-val { color: #1a8a4a; }
.sc-warning  .sc-val { color: #e07b00; }
.sc-danger   .sc-val { color: #cc0000; }

.two-col { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
.section-card { background: #fff; border-radius: 8px; border: 1px solid #dde1e7; overflow: hidden; }
.section-head { display: flex; align-items: center; justify-content: space-between; padding: 14px 20px; border-bottom: 1px solid #dde1e7; }
.section-head h3 { font-size: 14px; font-weight: 700; color: #1a3a5c; }
.section-head a  { font-size: 12px; color: #2563a8; text-decoration: none; }
.mini-tbl { width: 100%; border-collapse: collapse; }
.mini-tbl th { background: #f0f3f8; padding: 8px 12px; font-size: 12px; font-weight: 700; color: #1a3a5c; border-bottom: 1px solid #dde1e7; text-align: center; }
.mini-tbl td { padding: 8px 12px; font-size: 13px; border-bottom: 1px solid #f0f0f0; vertical-align: middle; }
.mini-tbl tr:last-child td { border-bottom: none; }
.mini-tbl .no-data td { text-align: center; padding: 24px; color: #999; font-size: 13px; }

.tx-bar { display: flex; gap: 8px; align-items: center; }
.tx-item { flex: 1; background: #f0f3f8; border-radius: 6px; padding: 10px; text-align: center; }
.tx-item .tx-n { font-size: 22px; font-weight: 700; }
.tx-item .tx-l { font-size: 11px; color: #666; margin-top: 2px; }
.tx-success .tx-n { color: #1a8a4a; }
.tx-fail    .tx-n { color: #cc0000; }
.tx-delay   .tx-n { color: #e07b00; }
.tx-process .tx-n { color: #1565c0; }

.req-stat { display: flex; flex-wrap: wrap; gap: 8px; padding: 16px 20px; }
.req-item { flex: 1; min-width: 80px; text-align: center; background: #f8f9fb; border-radius: 6px; padding: 10px 8px; }
.req-item .ri-n { font-size: 20px; font-weight: 700; color: #1a3a5c; }
.req-item .ri-l { font-size: 11px; color: #666; }

.notice-list { list-style: none; }
.notice-list li { display: flex; align-items: center; justify-content: space-between; padding: 10px 20px; border-bottom: 1px solid #f0f0f0; font-size: 13px; }
.notice-list li:last-child { border-bottom: none; }
.notice-list li a { color: #333; text-decoration: none; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; max-width: 300px; }
.notice-list li a:hover { color: #1a3a5c; text-decoration: underline; }
.notice-list .n-date { color: #999; font-size: 12px; flex-shrink: 0; }
.badge-imp { display: inline-block; padding: 1px 7px; background: #cc0000; color: #fff; border-radius: 3px; font-size: 11px; margin-right: 4px; }
</style>

<div class="page-title">
    <h2>대시보드</h2>
    <p class="breadcrumb">홈 &gt; 대시보드</p>
</div>

<!-- 요약 통계 -->
<div class="stat-row">
    <div class="stat-card sc-primary">
        <span class="sc-label">오늘 전송 건수</span>
        <span class="sc-val" id="todayTxCnt"><fmt:formatNumber value="${todayTxCnt}" pattern="#,###"/></span>
        <span class="sc-sub">당일 기준</span>
    </div>
    <div class="stat-card sc-danger">
        <span class="sc-label">진행 중 장애</span>
        <span class="sc-val"><fmt:formatNumber value="${activeFaultCnt}" pattern="#,###"/></span>
        <span class="sc-sub">발생/처리중</span>
    </div>
    <div class="stat-card sc-warning">
        <span class="sc-label">검토 대기 소요신청</span>
        <span class="sc-val"><fmt:formatNumber value="${pendingReqCnt}" pattern="#,###"/></span>
        <span class="sc-sub">SUBMIT 상태</span>
    </div>
    <div class="stat-card sc-success">
        <span class="sc-label">데이터 갱신</span>
        <span class="sc-val" style="font-size:18px;margin-top:4px;" id="lastRefresh">-</span>
        <span class="sc-sub"><button class="btn btn-secondary" style="height:28px;font-size:12px;" onclick="loadDashboard()">새로고침</button></span>
    </div>
</div>

<!-- TX 현황 + 소요신청 통계 -->
<div class="two-col" style="margin-bottom:16px;">
    <div class="section-card">
        <div class="section-head">
            <h3>📡 당일 연계 TX 현황</h3>
            <a href="${pageContext.request.contextPath}/monitoring/listView.do">전체보기 &gt;</a>
        </div>
        <div style="padding:16px 20px;" id="txSummaryArea">
            <div class="tx-bar">
                <div class="tx-item tx-success"><div class="tx-n" id="txSuccess">-</div><div class="tx-l">성공</div></div>
                <div class="tx-item tx-fail">   <div class="tx-n" id="txFail">-</div>   <div class="tx-l">실패</div></div>
                <div class="tx-item tx-delay">  <div class="tx-n" id="txDelay">-</div>  <div class="tx-l">지연</div></div>
                <div class="tx-item tx-process"><div class="tx-n" id="txProcess">-</div><div class="tx-l">처리중</div></div>
            </div>
            <div style="margin-top:10px;font-size:12px;color:#666;text-align:right;">
                평균 응답시간: <strong id="avgMs">-</strong> ms
            </div>
        </div>
    </div>
    <div class="section-card">
        <div class="section-head">
            <h3>📋 소요신청 현황</h3>
            <a href="${pageContext.request.contextPath}/requirement/listView.do">전체보기 &gt;</a>
        </div>
        <div class="req-stat" id="reqStatArea">
            <div class="req-item"><div class="ri-n" id="req-DRAFT">-</div><div class="ri-l">임시저장</div></div>
            <div class="req-item"><div class="ri-n" id="req-SUBMIT">-</div><div class="ri-l">제출</div></div>
            <div class="req-item"><div class="ri-n" id="req-REVIEW">-</div><div class="ri-l">검토중</div></div>
            <div class="req-item"><div class="ri-n" id="req-APPROVE">-</div><div class="ri-l">승인</div></div>
            <div class="req-item"><div class="ri-n" id="req-REJECT">-</div><div class="ri-l">반려</div></div>
            <div class="req-item"><div class="ri-n" id="req-COMPLETE">-</div><div class="ri-l">완료</div></div>
        </div>
    </div>
</div>

<!-- 최근 장애 + 공지사항 -->
<div class="two-col">
    <div class="section-card">
        <div class="section-head">
            <h3>🚨 최근 장애</h3>
            <a href="${pageContext.request.contextPath}/fault/listView.do">전체보기 &gt;</a>
        </div>
        <table class="mini-tbl">
            <thead>
                <tr>
                    <th>등급</th>
                    <th>장애제목</th>
                    <th>체계</th>
                    <th>상태</th>
                    <th>발생일시</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty recentFaultList}">
                        <tr class="no-data"><td colspan="5">장애 내역이 없습니다.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="f" items="${recentFaultList}">
                        <tr>
                            <td class="center">
                                <span class="badge badge-${f.faultGradeCd.toLowerCase()}">${f.faultGradeNm}</span>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/fault/detailView.do?faultNo=${f.faultNo}"
                                   style="color:#1a3a5c;text-decoration:none;">
                                    <c:out value="${f.faultTitle}"/>
                                </a>
                            </td>
                            <td class="center"><c:out value="${f.sysNm}"/></td>
                            <td class="center">
                                <span class="badge badge-${f.faultStatusCd.toLowerCase()}">${f.faultStatusNm}</span>
                            </td>
                            <td class="center" style="font-size:12px;">${f.occurDt}</td>
                        </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>

    <div class="section-card">
        <div class="section-head">
            <h3>📢 공지사항</h3>
            <a href="${pageContext.request.contextPath}/notice/listView.do">전체보기 &gt;</a>
        </div>
        <ul class="notice-list" id="noticeList">
            <li><span style="color:#999;font-size:13px;">공지사항을 불러오는 중...</span></li>
        </ul>
    </div>
</div>

<script>
$(function () {
    loadDashboard();
    // 3분마다 자동 갱신
    setInterval(loadDashboard, 180000);
});

function loadDashboard() {
    $('#lastRefresh').text('갱신 중...');

    $.getJSON(CTX + '/portal/dashboardData.do', function (res) {
        if (!res.success) return;
        var d = res.data;

        // TX 요약
        if (d.txSummary) {
            var tx = d.txSummary;
            $('#txSuccess').text(portal.numberWithComma(tx.SUCCESS_CNT || 0));
            $('#txFail')   .text(portal.numberWithComma(tx.FAIL_CNT    || 0));
            $('#txDelay')  .text(portal.numberWithComma(tx.DELAY_CNT   || 0));
            $('#txProcess').text(portal.numberWithComma(tx.PROCESS_CNT || 0));
            $('#avgMs')    .text(portal.numberWithComma(tx.AVG_ELAPSED_MS || 0));
        }

        // 소요신청 통계
        if (d.reqStatusStat) {
            $.each(d.reqStatusStat, function (i, s) {
                $('#req-' + s.STATUS_CD).text(portal.numberWithComma(s.CNT || 0));
            });
        }

        var now = new Date();
        $('#lastRefresh').text(
            ('0' + now.getHours()).slice(-2) + ':' +
            ('0' + now.getMinutes()).slice(-2) + ':' +
            ('0' + now.getSeconds()).slice(-2)
        );
    });
}
</script>

<%@ include file="/WEB-INF/jsp/layout/footer.jsp" %>
