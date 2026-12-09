# 코드 및 검증 근거

- 브랜치 `main`, 기준 HEAD `b679067`. 발표 내용은 작업 트리의 실제 구현을 읽고 정리했습니다. 이전 서식 변경이 남아 있으며 발표 제작 중 이를 덮어쓰지 않았습니다.
- 조사 범위는 애플리케이션과 테스트 Java, Thymeleaf, JavaScript/CSS, Flyway V1~V12, application 설정, Gradle, README, 제출 검증, 기존 슬라이드와 대본, Git 이력입니다.
- 기술 스택은 Java 17, Spring Boot, Spring Data JPA, Spring Security, Thymeleaf, JavaScript, CSS, Leaflet, MySQL입니다. [build.gradle](../../build.gradle) · [application.properties](../../src/main/resources/application.properties)
- 장소 및 출처 각 395건, 원천 4종, Java 259개는 제출 검증 기록의 값입니다. 이번 작업은 코드 자료 제작이며 외부 API나 실제 DB를 새로 호출하지 않았습니다.

## 슬라이드와 소스 매핑

### 01. 표지

- [README.md](../../README.md) · 서비스 범위 및 실행 방법
- [docs/submission/screenshots/places.png](../../docs/submission/screenshots/places.png) · 기존 제출 검증의 장소 목록 실화면

### 02. 개발 배경 및 목적

- [README.md](../../README.md) · 서비스 범위 및 실행 방법
- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역

### 03. 서비스 주요 기능

- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/java/com/cityroulette/domain/place/service/PlaceExplorerService.java](../../src/main/java/com/cityroulette/domain/place/service/PlaceExplorerService.java) · search, detail
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/domain/member/service/MemberService.java](../../src/main/java/com/cityroulette/domain/member/service/MemberService.java) · register

### 04. 시스템 아키텍처

- [src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java](../../src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java) · run, 공급자 선택 및 수집 호출
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java](../../src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java) · generate, POST /api/courses/generate
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

### 05. 공공데이터 API 활용

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증
- [src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java) · map, category
- [src/main/java/com/cityroulette/ingestion/place/mapper/BusanFoodiePlaceMapper.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/BusanFoodiePlaceMapper.java) · map, THEME_CONTENT 분류
- [src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java](../../src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java) · 키워드 검색 REST 요청
- [src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java) · search, searchSavedPlaces
- [src/main/resources/application-demo.properties](../../src/main/resources/application-demo.properties) · demo 출발지 로컬 DB 검색 설정
- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수

### 06. API 데이터 수집 원리

- [src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java](../../src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java) · run, 공급자 선택 및 수집 호출
- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java](../../src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java) · fetch, 부산 코드 확인
- [src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java](../../src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java) · map, 공급자 DTO 변환
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력

### 07. 데이터 정규화 및 통합

- [src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java](../../src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java) · contentid, title, mapx, mapy
- [src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java](../../src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java) · UC_SEQ, MAIN_TITLE, LAT, LNG
- [src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java](../../src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java) · 공통 필드와 PLACE / THEME_CONTENT
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java) · normalizeName, normalizeAddress
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거

### 08. 데이터베이스 설계

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/resources/db/migration/V4__create_trip_records_table.sql](../../src/main/resources/db/migration/V4__create_trip_records_table.sql) · 여행 기록과 회원 관계
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

### 09. 여행지 추천 알고리즘

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

### 10. 가중 랜덤 알고리즘

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

### 11. 여행 코스 생성 원리

- [src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java](../../src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java) · generate, POST /api/courses/generate
- [src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java](../../src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java) · placeCount 1~5, randomness 0~100
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성

### 12. 교통데이터 활용 원리

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/resources/db/migration/V8__create_bus_transport_tables.sql](../../src/main/resources/db/migration/V8__create_bus_transport_tables.sql) · 이전 교통 테이블, FK 및 정차 순서
- [src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql](../../src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql) · 이전 버스 정류장 좌표 인덱스
- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수

### 13. 주요 기능의 작동 원리

- [src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java](../../src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java) · issue, consume, 30분 TTL
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java](../../src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java) · store, load, validateOriginalFileName

### 14. 회원 관리 및 보안

- [src/main/java/com/cityroulette/domain/member/service/MemberService.java](../../src/main/java/com/cityroulette/domain/member/service/MemberService.java) · register
- [src/main/java/com/cityroulette/global/security/SecurityConfig.java](../../src/main/java/com/cityroulette/global/security/SecurityConfig.java) · passwordEncoder, securityFilterChain
- [src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java](../../src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java) · loadUserByUsername
- [src/main/resources/db/migration/V3__create_members_table.sql](../../src/main/resources/db/migration/V3__create_members_table.sql) · 회원 고유 키
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment

### 15. 서비스 시연

- [docs/submission/final-demo-guide.md](../../docs/submission/final-demo-guide.md) · 로컬 시연 절차
- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [docs/submission/screenshots/places.png](../../docs/submission/screenshots/places.png) · 기존 제출 검증의 장소 목록 실화면

### 16. 한계점 및 개선 방향

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

### 17. 프로젝트 개발 결과 및 마무리

- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수
- [submission/TEST-RESULTS.md](../../submission/TEST-RESULTS.md) · Java 및 MySQL 검증 기록
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute
- [README.md](../../README.md) · 서비스 범위 및 실행 방법

### A01. 전체 ERD의 현행 서비스 영역

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거
- [src/main/resources/db/migration/V3__create_members_table.sql](../../src/main/resources/db/migration/V3__create_members_table.sql) · 회원 고유 키
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/resources/db/migration/V4__create_trip_records_table.sql](../../src/main/resources/db/migration/V4__create_trip_records_table.sql) · 여행 기록과 회원 관계

### A02. Flyway에 남은 교통 스키마

- [src/main/resources/db/migration/V8__create_bus_transport_tables.sql](../../src/main/resources/db/migration/V8__create_bus_transport_tables.sql) · 이전 교통 테이블, FK 및 정차 순서
- [src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql](../../src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql) · 이전 버스 정류장 좌표 인덱스
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

### A03. 누적 가중치로 한 장소를 뽑는 방법

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## 검증 시 유의점

- [기존 10장 대본](../../docs/submission/presentation/final-presentation-script.md)의 Java 334개와 버스 추천 가중치 설명은 과거 버전을 전제로 합니다. 최신 추천과 생성은 NOT_EVALUATED를 반환하고 교통 연결 점수를 사용하지 않습니다.
- 버스 테이블은 SQL 마이그레이션의 역사적 범위로 남아 있습니다. 최신 애플리케이션 경로에서 버스 그래프와 실시간 도착 요청을 확인하지 못했습니다. Kakao 출발지 검색과 혼동하지 않습니다.
- 장소 수는 제출 SQL 복원 증빙의 집계이며 현재 실행 중인 DB를 읽어 다시 센 값은 아닙니다.
- 가중치 그래프는 소스 수식으로 만든 가상 네 장소의 첫 추첨입니다. 실제 사용자 추천 로그는 포함하지 않았습니다.

### 엔티티와 SQL을 대조할 때

- [PlaceSource.java](../../src/main/java/com/cityroulette/domain/place/entity/PlaceSource.java)의 공급자 및 외부 ID와 [V6](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql)의 복합 UNIQUE를 함께 확인합니다.
- [SavedCoursePlace.java](../../src/main/java/com/cityroulette/domain/course/entity/SavedCoursePlace.java)의 선택적 장소 참조에 대응해 [V10](../../src/main/resources/db/migration/V10__create_saved_courses.sql)은 원본 장소 삭제 시 FK를 null로 처리합니다. 저장된 이름 등 스냅샷을 유지하는 이유입니다.
- 버스는 Flyway 스키마에 해당하며 최신 코드에는 대응하는 JPA 경로 탐색 흐름이 없습니다. 발표에서는 부록 A02의 이전 설계로 설명합니다.
