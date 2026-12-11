# City Roulette

부산 관광 장소를 검색하고 즉흥 룰렛이나 맞춤 조건으로 여행 코스를 만드는 웹 프로그래밍 기말 프로젝트입니다.

## 주요 기능

- 장소 이름·구군·카테고리 검색과 페이지네이션
- 장소 상세와 출처·이미지 이용 정보, Leaflet 지도
- 즉흥 룰렛과 맞춤 코스 추천, 1~5개 장소의 방문 순서
- 회원가입·로그인, 코스 저장·수정·삭제, 장소 즐겨찾기
- 여행 기록 작성과 회원별 PNG 업로드·다운로드
- 공개 관광 데이터 수집·정규화·재수집 검증

## 구조와 구현
[![Architecture diagram](https://gitdiagram.com/diagram-badge.svg)](https://gitdiagram.com/kezluno2621/busan-city-roulette?utm_source=readme&utm_medium=badge)
<img width="11378" height="6330" alt="diagram" src="https://github.com/user-attachments/assets/80d20c95-3a5e-464e-88a4-16aa5cacc9cc" />
## 1. Project Overview

Java 17, Spring Boot 3.5, Spring MVC, Thymeleaf, JavaScript, Gradle, Spring Data JPA, MySQL 8, Flyway를 사용합니다. Controller가 요청을 받고, Service가 업무 규칙을 처리하며, Repository가 DB를 조회합니다. 공개 화면과 회원 기능의 접근 제어는 Spring Security가 담당합니다.

TourAPI, 부산명소, 부산맛집, 갈맷길에서 통합한 공개 데이터는 장소와 출처 각각 395건입니다. 수집기는 필드를 정규화하고 공급자와 원천 ID를 기준으로 재수집을 처리합니다. 추천은 카테고리·직선거리·다양성·데이터 품질을 점수화하며, 룰렛은 점수에 따라 중복 없이 장소를 고릅니다. 지도에는 위치와 방문 순서가 표시됩니다.

Kakao Local API는 출발지 검색에 사용합니다. 시연에서는 `LOCATION_SEARCH_LOCAL_ONLY=true`로 DB에 저장된 장소를 검색할 수 있습니다. [외부 API 설정](docs/features/external-api-setup.md)

## 로컬 실행

1. Java 17과 MySQL 8을 실행합니다.
2. 새 로컬 DB를 만들고 Spring Boot를 한 번 실행해 Flyway V1~V12를 적용합니다.
3. 제출용 SQL을 가져오고 앱을 다시 실행합니다.
4. [로컬 홈페이지](http://127.0.0.1:18090/)에서 장소 검색과 추천을 확인합니다. 저장 기능을 시연할 계정은 웹 화면에서 가입합니다.

환경변수, 실행 명령과 복원 순서는 [DB 재현 가이드](submission/db/README.md)에 있습니다. 카카오 키 없이도 적재된 장소를 기준으로 출발지를 검색할 수 있습니다. 지도 타일과 일부 장소 이미지는 인터넷 연결을 사용합니다.

## 제출 자료

- [제출 파일 안내](submission/README.md)
- [최종 프로젝트 보고서](docs/submission/final-project-report.md)
- [발표 대본과 로컬 시연 순서](docs/submission/final-demo-guide.md)
- [평가 기준과 구현 근거](submission/EVALUATION-MAPPING.md)
- [테스트 결과](submission/TEST-RESULTS.md)

Java 17에서 `gradlew.bat --offline clean build`로 JUnit/Spring 테스트 258개를 확인했습니다. Gradle 배포본과 의존성이 캐시되지 않은 PC에서는 첫 실행 때 인터넷 연결이 필요합니다.

## 회고와 후속 개발

위의 기능과 제출 자료는 기말 프로젝트에서 구현하고 검증한 범위입니다. 여행 진행과 장소별 기록 연결, 실제 교통 안내와 시뮬레이션 연동은 향후 개발 항목입니다.

- [프로젝트 회고록](docs/RETROSPECTIVE.md)
- [향후 개선 로드맵](docs/ROADMAP.md)
- [GitHub Issues](https://github.com/Kezluno2621/busan-city-roulette/issues)
