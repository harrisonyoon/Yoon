<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"  uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<c:set var="pageTitle" value="연계 소요신청 목록" />
<%@ include file="/WEB-INF/jsp/layout/header.jsp" %>
<script>var CTX = '${pageContext.request.contextPath}';</script>

<div class="page-title">
    <h2>연계 소요신청 목록</h2>
    <p class="breadcrumb">홈 &gt; 연계 소요관리 &gt; 소요신청 목록</p>
</div>

<!-- 검색 -->
<form id="searchForm" action="${pageContext.request.contextPath}/requirement/listView.do" method="get">
    <input type="hidden" name="pageIndex" value="${searchVO.pageIndex}" />
    <div class="search-area">
        <div class="search-row">
            <div class="search-item">
                <label>진행상태</label>
                <select name="progStatusCd">
                    <option value="">전체</option>
                    <option value="DRAFT"    ${searchVO.progStatusCd eq 'DRAFT'    ? 'selected' : ''}>임시저장</option>
                    <option value="SUBMIT"   ${searchVO.progStatusCd eq 'SUBMIT'   ? 'selected' : ''}>제출</option>
                    <option value="REVIEW"   ${searchVO.progStatusCd eq 'REVIEW'   ? 'selected' : ''}>검토중</option>
                    <option value="APPROVE"  ${searchVO.progStatusCd eq 'APPROVE'  ? 'selected' : ''}>승인</option>
                    <option value="REJECT"   ${searchVO.progStatusCd eq 'REJECT'   ? 'selected' : ''}>반려</option>
                    <option value="COMPLETE" ${searchVO.progStatusCd eq 'COMPLETE' ? 'selected' : ''}>완료</option>
                </select>
            </div>
            <div class="search-item">
                <label>검색어</label>
                <select name="searchCondition">
                    <option value="reqTitle">신청제목</option>
                </select>
                <input type="text" name="searchKeyword" value="${searchVO.searchKeyword}"
                       placeholder="검색어를 입력하세요" style="width:220px;">
            </div>
            <div class="search-item">
                <label>신청기간</label>
                <input type="date" name="searchFromDt" value="${searchVO.searchFromDt}">
                ~
                <input type="date" name="searchToDt" value="${searchVO.searchToDt}">
            </div>
            <div class="search-item">
                <button type="submit" class="btn-search">검색</button>
                <button type="button" class="btn-reset" onclick="location.href='${pageContext.request.contextPath}/requirement/listView.do'">초기화</button>
            </div>
        </div>
    </div>
</form>

<!-- 목록 영역 -->
<div class="card" style="padding:0;">
    <div style="display:flex;justify-content:space-between;align-items:center;padding:14px 20px;border-bottom:1px solid #dde1e7;">
        <span style="font-size:13px;">총 <strong style="color:#1a3a5c;">${totalCnt}</strong> 건</span>
        <a href="${pageContext.request.contextPath}/requirement/registView.do" class="btn btn-primary">+ 소요신청 등록</a>
    </div>
    <div class="tbl-wrap">
        <table class="tbl">
            <thead>
                <tr>
                    <th style="width:60px;">번호</th>
                    <th style="width:80px;">신청구분</th>
                    <th>신청제목</th>
                    <th style="width:110px;">신청 체계</th>
                    <th style="width:110px;">대상 체계</th>
                    <th style="width:80px;">우선순위</th>
                    <th style="width:90px;">진행상태</th>
                    <th style="width:90px;">신청자</th>
                    <th style="width:120px;">신청일시</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty list}">
                        <tr class="no-data"><td colspan="9">조회된 데이터가 없습니다.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="item" items="${list}" varStatus="idx">
                        <tr>
                            <td class="center">${totalCnt - (searchVO.pageIndex - 1) * searchVO.recordCountPerPage - idx.index}</td>
                            <td class="center"><c:out value="${item.reqTypeNm}"/></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/requirement/detailView.do?reqNo=${item.reqNo}"
                                   style="color:#1a3a5c;">
                                    <c:out value="${item.reqTitle}"/>
                                </a>
                            </td>
                            <td class="center"><c:out value="${item.reqSysNm}"/></td>
                            <td class="center"><c:out value="${item.tgtSysNm}"/></td>
                            <td class="center">
                                <span class="badge badge-${item.priorityCd.toLowerCase()}">
                                    <c:out value="${item.priorityNm}"/>
                                </span>
                            </td>
                            <td class="center">
                                <span class="badge badge-${item.progStatusCd.toLowerCase()}">
                                    <c:out value="${item.progStatusNm}"/>
                                </span>
                            </td>
                            <td class="center"><c:out value="${item.reqUserNm}"/></td>
                            <td class="center" style="font-size:12px;">${item.reqDt}</td>
                        </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>

    <!-- 페이징 -->
    <c:if test="${totalCnt > 0}">
    <div class="paging">
        <c:set var="totalPage"  value="${(totalCnt + searchVO.recordCountPerPage - 1) / searchVO.recordCountPerPage}" />
        <c:set var="startPage"  value="${(searchVO.pageIndex - 1) / 10 * 10 + 1}" />
        <c:set var="endPage"    value="${startPage + 9 < totalPage ? startPage + 9 : totalPage}" />

        <c:if test="${startPage > 1}">
            <a href="javascript:portal.goPage(${startPage - 1})">&laquo;</a>
        </c:if>
        <c:forEach begin="${startPage}" end="${endPage}" var="p">
            <c:choose>
                <c:when test="${p eq searchVO.pageIndex}">
                    <span class="current">${p}</span>
                </c:when>
                <c:otherwise>
                    <a href="javascript:portal.goPage(${p})">${p}</a>
                </c:otherwise>
            </c:choose>
        </c:forEach>
        <c:if test="${endPage < totalPage}">
            <a href="javascript:portal.goPage(${endPage + 1})">&raquo;</a>
        </c:if>
    </div>
    </c:if>
</div>

<%@ include file="/WEB-INF/jsp/layout/footer.jsp" %>
