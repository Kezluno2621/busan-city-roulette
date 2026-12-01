# City Roulette 최종 프로젝트 보고서

## 1. 프로젝트 개요

City Roulette는 부산 공공 관광데이터를 바탕으로 방문할 곳을 찾고 짧은 여행 코스를 구성하는 웹 서비스다. 여행 계획을 빨리 세우려는 사용자는 즉흥 룰렛을, 출발지나 취향을 지정하고 싶으면 맞춤 코스를 이용한다.

## 2. 기능 요구사항

| 사용자 | 이용 기능 |
| --- | --- |
| 비회원 | 장소 검색·상세·지도, 출발지 검색, 즉흥 룰렛과 맞춤 코스 생성 |
| 로그인 회원 | 코스 저장·제목 수정·삭제, 즐겨찾기, 여행 기록과 PNG 파일 관리 |
| 개발자 | 공공데이터 수집·정제·적재와 품질 검사 수동 실행 |

목록은 DB 조회 단계에서 페이지와 검색 범위를 제한한다. 실패하거나 후보가 모자라면 화면에서 이유를 전달한다. 회원 데이터는 인증된 사용자 기준으로 조회하고, 요청을 변경하는 폼과 API에는 CSRF 보호를 사용한다.

## 3. 시스템 설계

```mermaid
flowchart LR
    B["Thymeleaf·JS 화면"] --> C["Controller: 입력 검증·응답"]
    C --> S["Service: 추천·저장 규칙"]
    S --> R["Repository: JPA 조회·저장"]
    R --> M["MySQL"]
    API["공공 관광 API"] --> I["수집기·Mapper"]
    I --> M
```

장소 검색과 추천 화면은 웹 요청으로 동작한다. 공공데이터 적재는 별도의 수동 수집기를 통해 실행한다. Java 17, Spring Boot, Spring Security, Spring Data JPA, Thymeleaf, MySQL 8, Flyway, Leaflet을 사용했다.

## 4. DB 설계

| 테이블 | 역할 |
| --- | --- |
| `members` | 회원 정보와 BCrypt 비밀번호 해시 |
| `places`, `place_sources` | 대표 장소와 공급자별 원천, 이용 조건 |
| `import_runs`, `place_merge_candidates` | 수집 이력과 공급자 간 병합 검토 후보 |
| `saved_courses`, `saved_course_places` | 회원 코스와 방문 순서·장소 정보 스냅샷 |
| `place_favorites` | 회원별 장소 즐겨찾기와 중복 방지 |
| `trip_records` | 회원 여행 기록과 첨부 파일 정보 |

```mermaid
erDiagram
    MEMBERS ||--o{ SAVED_COURSES : saves
    SAVED_COURSES ||--o{ SAVED_COURSE_PLACES : orders
    PLACES o|--o{ SAVED_COURSE_PLACES : references
    MEMBERS ||--o{ PLACE_FAVORITES : selects
    PLACES ||--o{ PLACE_FAVORITES : receives
    PLACES ||--o{ PLACE_SOURCES : has
    MEMBERS ||--o{ TRIP_RECORDS : writes
```

이전 단계에서 만든 버스 테이블 및 저장 코스의 교통 상태 컬럼은 Flyway 이력과 기존 DB 호환을 위해 스키마에 남아 있다. 현재 제출용 SQL은 장소와 출처만 채운다.

## 5. 핵심 구현

**수집·정규화** TourAPI, 부산명소, 부산맛집, 갈맷길에서 장소를 확보했다. 공급자의 응답을 DTO로 받고 Mapper로 이름·행정구역·좌표·카테고리를 변환한다. `(provider, external_id)`로 동일 출처를 식별한다. 서로 다른 공급자의 장소는 유사하더라도 병합 후보로만 남긴다. 이미지 표시는 출처별 이용 조건을 확인한다.

**추천·룰렛** DB에서 출발 위치와 사용자 조건에 맞는 후보를 제한한다. Haversine 직선거리, 카테고리 적합도, 다양성, 데이터 품질에 가중치를 적용한다. 랜덤성이 커지면 후보 범위와 선택 확률이 달라지며, 선택한 장소는 다시 뽑지 않는다. 같은 데이터·조건·seed는 같은 결과를 재현한다. 방문 순서는 거리를 기준으로 배치하고 카테고리 편중을 줄인다.

**권한·파일·저장** Spring Security가 로그인과 세션을 관리하고 비밀번호를 BCrypt로 해시한다. 저장 코스 수정·삭제와 여행 기록 파일 다운로드는 소유권을 확인한다. 파일 업로드는 PNG의 검증 결과와 제한을 적용한다. 저장 코스에는 방문 당시의 장소명·좌표와 순서를 함께 기록한다.

## 6. 결과와 테스트

| 확인 항목 | 결과 |
| --- | --- |
| Java 17 Gradle clean build | JUnit/Spring 259개 통과 |
| JavaScript 지도 테스트 | Node.js 3개 통과 |
| 제출 SQL 복원 | 임시 MySQL 8.0.46에 Flyway 12개 적용, 장소와 출처 각 395건 |
| 데이터 무결성 | 연결되지 않은 출처 0, 원천 키 중복 0 |
| 로컬 시연 | 메인 HTTP 200, 장소 API 총 395건 확인 |

## 7. 한계와 결론

지도는 등록된 위치와 순서를 보여준다. 운영시간·가격 데이터가 부족해 이용 시간과 예산을 확정할 수 없다. 카카오 장소 검색과 외부 지도 자원은 실행 환경의 인터넷 연결에 영향을 받는다.

최종 결과물은 공공데이터를 자체 DB에 재현하고 검색·추천·회원별 저장까지 하나의 흐름으로 시연할 수 있는 로컬 웹 프로젝트다.
