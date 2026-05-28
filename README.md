# 연계 통합관리 포털 (Linkage Integration Management Portal)

전자정부프레임워크 4.1 기반 연계 통합관리 포털 시스템

---

## 기술 스택

| 구분 | 기술 |
|------|------|
| 프레임워크 | 전자정부프레임워크 4.1 (Spring 5.3) |
| DB | Oracle 19c |
| ORM | MyBatis 3.5 |
| 보안 | Spring Security 5.7 |
| 빌드 | Maven 3.8 |
| Java | JDK 11 |
| View | JSP / JSTL |
| WAS | Tomcat 9 |

---

## 프로젝트 구조

```
linkage-portal/
├── src/main/java/kr/go/portal/
│   ├── common/
│   │   ├── advice/        # 전역 예외 처리
│   │   ├── exception/     # BizException
│   │   ├── interceptor/   # 인증/IP차단 인터셉터
│   │   └── util/          # CommonVO, ApiResponse
│   └── domain/
│       ├── auth/          # 인증 (로그인, 로그아웃, IP차단, 사용자로그)
│       ├── user/          # 사용자 관리 (등록/수정/임시비밀번호)
│       ├── code/          # 코드 관리
│       ├── standard/      # 연계 표준관리
│       ├── requirement/   # 연계 소요신청 (전주기 관리)
│       ├── document/      # 연계 통제문서 관리
│       ├── monitoring/    # 모니터링/대시보드/트랜잭션 추적
│       ├── test/          # 연계 테스트 관리
│       ├── fault/         # 장애 대응 관리
│       ├── statistics/    # 통계
│       └── notice/        # 공지사항/게시판
├── src/main/resources/
│   ├── mapper/            # MyBatis XML (도메인별)
│   ├── spring/
│   │   ├── context-datasource.xml   # DB/MyBatis 설정
│   │   ├── context-security.xml     # Spring Security
│   │   └── mybatis-config.xml
│   └── sql/
│       └── ddl_oracle.sql           # Oracle DDL + 기초데이터
└── src/main/webapp/
    ├── WEB-INF/
    │   ├── config/dispatcher-servlet.xml
    │   ├── web.xml
    │   └── jsp/           # JSP 화면
    ├── css/
    └── js/
```

---

## 주요 기능

### ✅ 구현된 도메인

| 도메인 | 기능 |
|--------|------|
| **인증/보안** | 로그인, 로그아웃, IP 차단, 계정 잠금(5회 실패), 임시비밀번호, 동시 로그인 제한 |
| **사용자 관리** | 등록/수정/삭제, 아이디 찾기, 임시비밀번호 발급, 접근권한 관리 |
| **연계 소요신청** | 전주기 관리 (임시저장→제출→검토→승인/반려), 이력 관리, 검증 관리 |
| **연계 통제문서** | 합의서/통제문서 등록, 이력 관리, 현행화 |
| **모니터링** | 트랜잭션 추적, 연계구간 추적, 지연 현황, 재처리, 대시보드 |
| **장애 대응** | 장애 등록/조치/통지/보고, 상태 관리, 통계 |
| **통계** | 장애 등급별/월별, 소요신청 상태별, 전송량 통계 |
| **공통** | 코드 관리, 체계정보 관리, 공지사항, 사용자 로그 |

---

## 설치 및 실행

### 1. 사전 요구사항

- JDK 11+
- Maven 3.8+
- Oracle 19c (또는 Oracle XE)
- Tomcat 9
- 전자정부 Maven Repository 설정

### 2. Oracle 설정

```sql
-- 1. 스키마 생성
CREATE USER LINKAGE_PORTAL IDENTIFIED BY linkage1234;
GRANT CONNECT, RESOURCE, DBA TO LINKAGE_PORTAL;

-- 2. DDL 실행
sqlplus LINKAGE_PORTAL/linkage1234@localhost:1521/ORCL @src/main/resources/sql/ddl_oracle.sql
```

### 3. DB 연결 설정 수정

`src/main/resources/spring/context-datasource.xml`에서 DB 접속 정보 수정:

```xml
<property name="jdbcUrl"  value="jdbc:oracle:thin:@localhost:1521:ORCL" />
<property name="username" value="LINKAGE_PORTAL" />
<property name="password" value="linkage1234" />
```

### 4. 빌드 및 배포

```bash
# 빌드
mvn clean package -DskipTests

# Tomcat에 배포
cp target/linkage-portal.war $TOMCAT_HOME/webapps/
```

### 5. 초기 로그인

| 구분 | 값 |
|------|----|
| URL | http://localhost:8080/linkage-portal |
| 관리자 ID | admin |
| 초기 비밀번호 | admin1234 |

> ⚠️ 운영 배포 전 반드시 비밀번호 변경 및 BCrypt 해시 갱신 필요

---

## 주요 API 엔드포인트

### 인증
| Method | URL | 설명 |
|--------|-----|------|
| POST | /auth/login.do | 로그인 |
| GET  | /auth/logout.do | 로그아웃 |

### 사용자
| Method | URL | 설명 |
|--------|-----|------|
| GET  | /user/listView.do | 목록 화면 |
| POST | /user/regist.do   | 등록 |
| PUT  | /user/update.do   | 수정 |
| POST | /user/issueTmpPwd.do | 임시비밀번호 발급 |

### 연계 소요신청
| Method | URL | 설명 |
|--------|-----|------|
| GET  | /requirement/listView.do | 목록 화면 |
| POST | /requirement/regist.do   | 신청 등록 |
| POST | /requirement/submit.do   | 제출 |
| POST | /requirement/review.do   | 검토 |
| POST | /requirement/approve.do  | 승인 |
| POST | /requirement/reject.do   | 반려 |

### 장애 관리
| Method | URL | 설명 |
|--------|-----|------|
| GET  | /fault/listView.do       | 목록 화면 |
| POST | /fault/regist.do         | 장애 등록 |
| POST | /fault/changeStatus.do   | 상태 변경 |
| POST | /fault/notify.do         | 통지 |
| POST | /fault/report.do         | 보고 |

### 모니터링/대시보드
| Method | URL | 설명 |
|--------|-----|------|
| GET | /portal/main.do           | 포털 메인 |
| GET | /portal/dashboardData.do  | 대시보드 데이터 (AJAX) |

---

## IP 차단 기능

로그인 시 세션에 IP 저장 → 매 요청 시 현재 IP와 비교.
다른 IP에서 접속 시:
1. 세션 즉시 무효화
2. `TB_USER_LOG`에 `IP_MISMATCH` 로그 기록
3. 로그인 화면으로 리다이렉트 (경고 메시지 표시)

---

## 보안 고려사항

- BCrypt 비밀번호 암호화
- 로그인 실패 5회 계정 자동 잠금
- CSRF 토큰 적용
- 세션 고정 공격 방어 (Session Fixation Protection)
- 동시 로그인 1개 제한
- IP 기반 세션 무결성 검증
- 임시비밀번호 발급 후 강제 변경

---

## 추가 개발 필요 사항

전체 요구사항 중 아래 항목은 추가 개발이 필요합니다:

1. **연계 표준정의서 관리** - 표준문서 등록/조회/버전관리
2. **연계 테스트 전체** - 테스트 수행/시나리오/평가요청
3. **통계 화면** - Chart.js 또는 ECharts 기반 시각화
4. **파일 업로드/다운로드** - 문서 첨부 기능
5. **이메일 발송** - 임시비밀번호/장애통지 메일
6. **ESB/MQ 연동** - 실시간 모니터링 데이터 수집
7. **게시판** - 일반 게시판 CRUD
8. **엑셀 다운로드** - POI 기반 목록 출력
