# 데이터 흐름

## 웹 요청과 회원 기능

```mermaid
flowchart LR
    Browser["브라우저: 폼 또는 Fetch"] --> Filter["Spring Security 필터"]
    Filter --> Controller["Controller: URL과 입력 처리"]
    Controller --> Service["Service: 검증과 업무 규칙"]
    Service --> Repository["Repository: JPA 쿼리"]
    Repository --> MySQL[(MySQL)]
    Service --> Model["화면 모델 또는 응답 DTO"]
    Model --> Browser
```

공개 탐색은 로그인 없이 가능하다. 가입 입력은 회원 서비스가 검증하고 BCrypt 해시를 저장한다. 로그인 요청의 입력 비밀번호는 Spring Security가 저장된 해시와 비교한다. 회원 전용 코스, 즐겨찾기, 기록 및 다운로드에서는 인증된 사용자와 리소스의 소유권을 확인한다. 상태를 바꾸는 요청에는 CSRF 검증도 적용된다.

## 관광 데이터 수집

```mermaid
flowchart LR
    Runner["명시적 수집 Runner"] --> Client["공급자 API Client"]
    Client --> Dto["공급자 응답 DTO"]
    Dto --> Mapper["Mapper: 표준 분류와 값 정규화"]
    Mapper --> Validation["레코드 유형과 원천 키 검증"]
    Validation --> Importer["PlaceImportService"]
    Importer --> Place["Place / PlaceSource"]
    Importer --> Candidate["검토용 병합 후보"]
    Runner --> History["ImportRun과 실행 결과"]
```

페이지별 응답은 공급자 오류와 레코드 상태를 확인해 분류한다. 이름과 주소의 표준형, 좌표 유효성, 카테고리, 출처와 이용 조건을 정리한다. 같은 공급자의 동일한 원천 ID는 기존 출처의 연결을 이용한다. 유사한 타 공급자 장소는 병합 후보로 기록한다. Dry-run은 결과를 집계하며 장소 데이터에 쓰지 않는다.

## 장소 추천과 코스 생성

```mermaid
flowchart LR
    Form["출발지·선호·지역·모드"] --> Recommend["PersonalizedRecommendationService"]
    Recommend --> Candidates["RecommendationCandidateFilter"]
    Candidates --> Scores["RecommendationScorer"]
    Scores --> Course["CourseCandidateSelector"]
    Course --> Order["CourseOrderingService"]
    Order --> Result["응답: 추천 이유·방문 순서·제한사항"]
```
