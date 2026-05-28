package kr.go.portal.common.util;

import java.io.Serializable;

/**
 * 공통 VO - 페이징 및 검색조건 기본 클래스
 * 전자정부프레임워크 표준 패턴
 */
public class CommonVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 현재 페이지 번호 */
    private int pageIndex = 1;
    /** 페이지당 레코드 수 */
    private int recordCountPerPage = 10;
    /** 검색 시작 위치 (Oracle ROWNUM용) */
    private int firstIndex = 1;
    /** 검색 조건 항목 */
    private String searchCondition = "";
    /** 검색 키워드 */
    private String searchKeyword = "";
    /** 검색 시작일 */
    private String searchFromDt = "";
    /** 검색 종료일 */
    private String searchToDt = "";
    /** 상태 코드 */
    private String statusCd = "";
    /** 정렬 컬럼 */
    private String sortColumn = "";
    /** 정렬 방향 */
    private String sortDir = "DESC";

    public int getPageIndex() { return pageIndex; }
    public void setPageIndex(int pageIndex) {
        this.pageIndex = pageIndex;
        this.firstIndex = (pageIndex - 1) * recordCountPerPage + 1;
    }

    public int getRecordCountPerPage() { return recordCountPerPage; }
    public void setRecordCountPerPage(int recordCountPerPage) {
        this.recordCountPerPage = recordCountPerPage;
    }

    public int getFirstIndex() { return firstIndex; }
    public void setFirstIndex(int firstIndex) { this.firstIndex = firstIndex; }

    public int getLastIndex() { return firstIndex + recordCountPerPage - 1; }

    public String getSearchCondition() { return searchCondition; }
    public void setSearchCondition(String searchCondition) { this.searchCondition = searchCondition; }

    public String getSearchKeyword() { return searchKeyword; }
    public void setSearchKeyword(String searchKeyword) { this.searchKeyword = searchKeyword; }

    public String getSearchFromDt() { return searchFromDt; }
    public void setSearchFromDt(String searchFromDt) { this.searchFromDt = searchFromDt; }

    public String getSearchToDt() { return searchToDt; }
    public void setSearchToDt(String searchToDt) { this.searchToDt = searchToDt; }

    public String getStatusCd() { return statusCd; }
    public void setStatusCd(String statusCd) { this.statusCd = statusCd; }

    public String getSortColumn() { return sortColumn; }
    public void setSortColumn(String sortColumn) { this.sortColumn = sortColumn; }

    public String getSortDir() { return sortDir; }
    public void setSortDir(String sortDir) { this.sortDir = sortDir; }
}
