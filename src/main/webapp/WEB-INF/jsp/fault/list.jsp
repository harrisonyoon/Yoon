<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="장애 관리" />
<%@ include file="/WEB-INF/jsp/layout/header.jsp" %>
<script>var CTX = '${pageContext.request.contextPath}';</script>

<div class="page-title">
    <h2>장애 관리</h2>
    <p class="breadcrumb">홈 &gt; 장애 관리 &gt; 장애 목록</p>
</div>

<form id="searchForm" action="${pageContext.request.contextPath}/fault/listView.do" method="get">
    <input type="hidden" name="pageIndex" value="${searchVO.pageIndex}" />
    <div class="search-area">
        <div class="search-row">
            <div class="search-item">
                <label>장애상태</label>
                <select name="faultStatusCd">
                    <option value="">전체</option>
                    <option value="OCCUR"   ${searchVO.faultStatusCd eq 'OCCUR'   ? 'selected' : ''}>발생</option>
                    <option value="PROCESS" ${searchVO.faultStatusCd eq 'PROCESS' ? 'selected' : ''}>처리중</option>
                    <option value="RESOLVE" ${searchVO.faultStatusCd eq 'RESOLVE' ? 'selected' : ''}>복구완료</option>
                    <option value="CLOSE"   ${searchVO.faultStatusCd eq 'CLOSE'   ? 'selected' : ''}>종료</option>
                </select>
            </div>
            <div class="search-item">
                <label>장애등급</label>
                <select name="faultGradeCd">
                    <option value="">전체</option>
                    <option value="CRITICAL">긴급(P1)</option>
                    <option value="HIGH">높음(P2)</option>
                    <option value="MID">중간(P3)</option>
                    <option value="LOW">낮음(P4)</option>
                </select>
            </div>
            <div class="search-item">
                <label>발생기간</label>
                <input type="date" name="searchFromDt" value="${searchVO.searchFromDt}">
                ~
                <input type="date" name="searchToDt" value="${searchVO.searchToDt}">
            </div>
            <div class="search-item">
                <button type="submit" class="btn-search">검색</button>
                <button type="button" class="btn-reset"
                    onclick="location.href='${pageContext.request.contextPath}/fault/listView.do'">초기화</button>
            </div>
        </div>
    </div>
</form>

<div class="card" style="padding:0;">
    <div style="display:flex;justify-content:space-between;align-items:center;padding:14px 20px;border-bottom:1px solid #dde1e7;">
        <span style="font-size:13px;">총 <strong style="color:#1a3a5c;">${totalCnt}</strong> 건</span>
        <a href="${pageContext.request.contextPath}/fault/registView.do" class="btn btn-primary">+ 장애 등록</a>
    </div>
    <div class="tbl-wrap">
        <table class="tbl">
            <thead>
                <tr>
                    <th style="width:60px;">번호</th>
                    <th style="width:80px;">등급</th>
                    <th>장애제목</th>
                    <th style="width:90px;">체계</th>
                    <th style="width:80px;">장애유형</th>
                    <th style="width:90px;">상태</th>
                    <th style="width:60px;">통지</th>
                    <th style="width:60px;">보고</th>
                    <th style="width:80px;">다운타임</th>
                    <th style="width:120px;">발생일시</th>
                    <th style="width:80px;">처리</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty list}">
                        <tr class="no-data"><td colspan="11">조회된 장애 내역이 없습니다.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="f" items="${list}" varStatus="idx">
                        <tr>
                            <td class="center">${totalCnt - (searchVO.pageIndex-1)*searchVO.recordCountPerPage - idx.index}</td>
                            <td class="center">
                                <span class="badge badge-${f.faultGradeCd.toLowerCase()}">
                                    <c:out value="${f.faultGradeNm}"/>
                                </span>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/fault/detailView.do?faultNo=${f.faultNo}"
                                   style="color:#1a3a5c;">
                                    <c:out value="${f.faultTitle}"/>
                                </a>
                            </td>
                            <td class="center"><c:out value="${f.sysNm}"/></td>
                            <td class="center"><c:out value="${f.faultTypeNm}"/></td>
                            <td class="center">
                                <span class="badge badge-${f.faultStatusCd.toLowerCase()}">
                                    <c:out value="${f.faultStatusNm}"/>
                                </span>
                            </td>
                            <td class="center">
                                <span style="color:${f.notifyYn eq 'Y' ? '#1a8a4a' : '#cc0000'};">
                                    ${f.notifyYn eq 'Y' ? '완료' : '미완'}
                                </span>
                            </td>
                            <td class="center">
                                <span style="color:${f.reportYn eq 'Y' ? '#1a8a4a' : '#cc0000'};">
                                    ${f.reportYn eq 'Y' ? '완료' : '미완'}
                                </span>
                            </td>
                            <td class="center">
                                <c:choose>
                                    <c:when test="${not empty f.downTimeMin}">
                                        <c:out value="${f.downTimeMin}"/>분
                                    </c:when>
                                    <c:otherwise>-</c:otherwise>
                                </c:choose>
                            </td>
                            <td class="center" style="font-size:12px;">${f.occurDt}</td>
                            <td class="center">
                                <c:if test="${f.faultStatusCd ne 'CLOSE'}">
                                    <button class="btn btn-warning" style="height:28px;font-size:12px;padding:0 10px;"
                                        onclick="changeStatus(${f.faultNo}, '${f.faultStatusCd}')">처리</button>
                                </c:if>
                            </td>
                        </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
</div>

<!-- 상태 변경 모달 -->
<div id="statusModal" class="modal-overlay">
    <div class="modal-box">
        <div class="modal-header">
            <span class="modal-title">장애 상태 변경</span>
            <button class="modal-close" onclick="portal.closeModal('statusModal')">&times;</button>
        </div>
        <div class="modal-body">
            <input type="hidden" id="modalFaultNo">
            <table class="form-table">
                <tr>
                    <th>변경 상태</th>
                    <td>
                        <select id="modalStatus">
                            <option value="PROCESS">처리중</option>
                            <option value="RESOLVE">복구완료</option>
                            <option value="CLOSE">종료</option>
                        </select>
                    </td>
                </tr>
                <tr>
                    <th>조치내용</th>
                    <td><textarea id="modalAction" rows="4" placeholder="조치내용을 입력하세요"></textarea></td>
                </tr>
            </table>
        </div>
        <div class="modal-footer">
            <button class="btn btn-secondary" onclick="portal.closeModal('statusModal')">취소</button>
            <button class="btn btn-primary" onclick="doChangeStatus()">변경</button>
        </div>
    </div>
</div>

<script>
function changeStatus(faultNo, curStatus) {
    $('#modalFaultNo').val(faultNo);
    $('#modalAction').val('');
    portal.openModal('statusModal');
}

function doChangeStatus() {
    var faultNo = $('#modalFaultNo').val();
    var statusCd = $('#modalStatus').val();
    var actionCont = $('#modalAction').val();

    $.post(CTX + '/fault/changeStatus.do', {
        faultNo: faultNo,
        statusCd: statusCd,
        actionCont: actionCont
    }, function (res) {
        if (res.success) {
            portal.toast('상태가 변경되었습니다.');
            portal.closeModal('statusModal');
            setTimeout(function () { location.reload(); }, 800);
        } else {
            portal.alert(res.message);
        }
    }, 'json');
}
</script>

<%@ include file="/WEB-INF/jsp/layout/footer.jsp" %>
