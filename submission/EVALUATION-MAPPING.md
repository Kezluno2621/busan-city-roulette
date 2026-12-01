# 평가 기준별 구현 근거

| 평가 요소 | 발표에서 보여줄 기능 | 함께 확인할 코드 |
| --- | --- | --- |
| 웹 구현과 3계층 | 장소 목록의 검색·페이지네이션 | `PlaceExplorerController`, `PlaceExplorerService`, `PlaceRepository` |
| DB 처리 | 회차별 코스 저장과 방문 순서 | `SavedCourseService`, Flyway V10 |
| 회원 서비스 | 회원가입·로그인과 소유권 검사 | `SecurityConfig`, `MemberService`, `SavedCourseService` |
| 파일 처리 | 여행 기록의 PNG 업로드·다운로드 | `domain.trip`의 Controller, Service, 파일 저장 로직 |
| 별도 DB 생성·수집 프로그램 | 공급자별 수집, Dry-run, 재수집 중복 판별 | `PlaceImportRunner`, `PlaceCollectionService`, `PlaceImportService` |
| 구현 노력과 창의성 | 후보 점수, 가중 랜덤, 방문 순서 생성 | `RecommendationScorer`, `CourseCandidateSelector`, `CourseOrderingService` |
| 실행 재현성 | 비식별 SQL 복원과 자동화 테스트 | [DB 재현](db/README.md), [테스트 결과](TEST-RESULTS.md) |

발표 때는 수집 프로그램이 `places`와 `place_sources`를 어떻게 만들고 새 원천 ID와 기존 원천 ID를 어떻게 처리하는지 먼저 보여준다.
