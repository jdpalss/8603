# 공급망 탄소배출량 관리 시스템 (Supply Chain Carbon Emission Management System)

## 프로젝트 개요

공급망 전체의 탄소배출량을 체계적으로 수집, 관리, 모니터링할 수 있는 웹 기반 시스템입니다.

### 주요 기능

- **공급망 관리**: 상위티어-하위티어 업체 관계 관리
- **탄소배출량 추적**: Scope 1, 2, 3 상세 배출량 입력/관리
- **대시보드**: 실시간 차트 및 시각화된 배출량 분석
- **권한 관리**: 티어별 차별화된 접근 권한
- **AI 챗봇**: Spring AI 기반 입력 가이드 및 문의 응답
- **데이터 공유**: 상위티어의 하위티어 배출량 통합 조회

### 기술 스택

- **Backend**: Spring Boot 3, JDK 17
- **Database**: MariaDB
- **Frontend**: Thymeleaf + Bootstrap 5
- **AI**: Spring AI (OpenAI, Gemini, Claude 지원)
- **Container**: Docker Compose + Podman
- **Testing**: Playwright, JUnit 5

### 시스템 아키텍처

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   상위티어      │    │   하위티어      │    │  슈퍼관리자     │
│   (통합조회)    │    │   (데이터입력)  │    │  (시스템관리)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
          │                        │                        │
          └────────────────────────┼────────────────────────┘
                                   │
                    ┌─────────────────────────┐
                    │     Spring Boot App     │
                    │   (Authentication)      │
                    │   (Authorization)       │
                    │   (Business Logic)      │
                    └─────────────────────────┘
                                   │
                    ┌─────────────────────────┐
                    │       MariaDB           │
                    │   (Carbon Emissions)    │
                    │   (Supply Chain)        │
                    │   (Companies)           │
                    └─────────────────────────┘
```

## 빠른 시작

### 전제 조건

- JDK 17+
- Docker & Podman
- MariaDB (localhost:3306)

### 실행 방법

1. **저장소 클론**
   ```bash
   git clone https://github.com/jdpalss/8603.git
   cd 8603
   ```

2. **데이터베이스 설정**
   ```sql
   CREATE DATABASE `global-esg-ai-pass`;
   ```

3. **애플리케이션 실행**
   ```bash
   ./mvnw spring-boot:run
   ```

4. **브라우저 접속**
   ```
   http://localhost:8080
   ```

## 프로젝트 구조

```
8603/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/supplychain/carbon/
│   │   │       ├── entity/          # JPA 엔티티
│   │   │       ├── repository/      # 데이터 접근 계층
│   │   │       ├── service/         # 비즈니스 로직
│   │   │       ├── controller/      # 웹 컨트롤러
│   │   │       ├── dto/             # 데이터 전송 객체
│   │   │       ├── config/          # 설정 클래스
│   │   │       ├── security/        # 보안 설정
│   │   │       └── ai/              # Spring AI 챗봇
│   │   └── resources/
│   │       ├── templates/           # Thymeleaf 템플릿
│   │       ├── static/              # 정적 리소스
│   │       └── application.yml      # 설정 파일
│   └── test/                        # 테스트 코드
├── docker/                          # Docker 설정
├── docs/                            # 프로젝트 문서
└── sql/                             # 데이터베이스 스크립트
```

## 개발 로드맵

- [x] 프로젝트 초기 설정
- [ ] 데이터베이스 스키마 설계
- [ ] 인증/권한 시스템
- [ ] 공급망 관리 기능
- [ ] 탄소배출량 CRUD
- [ ] 대시보드 & 차트
- [ ] Spring AI 챗봇
- [ ] Docker 컨테이너화
- [ ] 테스트 케이스 작성

## 라이센스

MIT License

## 기여 방법

1. Fork the Project
2. Create your Feature Branch (`git checkout -b feature/AmazingFeature`)
3. Commit your Changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the Branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request