# 슬라이드별 발표자 학습 자료

권장 학습 순서는 06 API 요청과 변환 → 07 중복 처리 → 09 점수 → 10 추첨 → 11 방문 순서 → 12 교통 범위 → 13·14 저장과 접근 제어입니다. 코드를 찾을 때는 아래 상대 경로와 메서드명을 사용합니다.

## 01. 표지

- **핵심 내용** — 공공데이터 기반 맞춤형 여행 코스 추천 웹 서비스
- **목적** — 여행지를 함께 비교할 단일 웹 화면을 제공한다.
- **입력** — 부산 공공 관광정보와 사용자 입력
- **내부 처리·호출 관계** — 데이터를 먼저 통합하고, 사용자 요청 때 추천과 코스 생성을 수행한다.
- **출력** — 검색, 추천, 코스 저장으로 이어지는 서비스
- **한계** — 대표 화면은 기존 제출 당시의 공개 장소 목록이다.
- **추가 확인** — 검증된 제출 데이터 수치를 17장에서 설명합니다. 발표자 이름은 PPT 표지나 오프닝에서 직접 기재할 수 있습니다.

**관련 클래스·메서드와 실제 경로**

- [README.md](../../README.md) · 서비스 범위 및 실행 방법
- [docs/submission/screenshots/places.png](../../docs/submission/screenshots/places.png) · 기존 제출 검증의 장소 목록 실화면

**발표 대본**

부산에서 어디를 갈지 정하는 시간을 줄이고 싶었습니다. City Roulette는 공개 관광정보를 직접 모아서, 사용자 조건에 맞는 장소를 고르고 방문 순서까지 제안하는 웹 서비스입니다.

**예상 질문과 답변**

이 슬라이드는 무엇을 설명하나요? 여행지를 함께 비교할 단일 웹 화면을 제공한다. 검색, 추천, 코스 저장으로 이어지는 서비스

## 02. 개발 배경 및 목적

- **핵심 내용** — 장소를 찾은 뒤 방문 순서를 정하기까지의 반복을 줄였습니다
- **목적** — 검색을 반복하는 비용을 줄이고 여행 선택권을 남긴다.
- **입력** — 지역과 취향, 또는 즉흥 모드
- **내부 처리·호출 관계** — 흩어진 출처를 장소 DB로 묶고 조건 점수와 랜덤성을 조합한다.
- **출력** — 탐색과 코스 생성 두 흐름
- **한계** — 입력 기반 규칙 추천이며 사용자 취향을 자동으로 학습하지 않는다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [README.md](../../README.md) · 서비스 범위 및 실행 방법
- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역

**발표 대본**

부산 여행을 계획할 때는 장소를 여러 곳에서 찾고, 후보를 고른 뒤, 방문 순서를 다시 정해야 합니다. 그래서 장소는 한곳에서 검색하고, 취향과 거리가 반영된 후보를 뽑아 방문 순서까지 지도에서 보도록 만들었습니다.

**예상 질문과 답변**

**왜 그냥 무작위로 추천하지 않았나요?** 지역과 거리, 선호 유형에 맞는 후보 안에서 추첨하면 무관한 후보를 줄이면서 새로운 장소를 제안할 수 있습니다.

## 03. 서비스 주요 기능

- **핵심 내용** — 공개 기능으로 여행을 계획하고, 로그인 후 결과를 보관합니다
- **목적** — 여행 준비와 방문 후 기록을 연결한다.
- **입력** — 키워드, 코스 조건, 로그인 세션, 여행 기록
- **내부 처리·호출 관계** — 검색 및 코스 만들기는 공개 경로에서 처리하고 회원 기능은 세션으로 소유자를 식별한다.
- **출력** — 장소 목록과 지도, 코스, 즐겨찾기 및 여행 기록
- **한계** — 현재 교통 경로 조회 기능은 제공 범위에서 제외된다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/java/com/cityroulette/domain/place/service/PlaceExplorerService.java](../../src/main/java/com/cityroulette/domain/place/service/PlaceExplorerService.java) · search, detail
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/domain/member/service/MemberService.java](../../src/main/java/com/cityroulette/domain/member/service/MemberService.java) · register

**발표 대본**

비회원도 통합 장소 DB를 검색하고 즉흥 코스나 맞춤 코스를 만들 수 있습니다. 즉흥은 기본 설정으로 시작하고, 맞춤은 출발지와 선호 조건을 반영합니다. 로그인하면 서버에서 만든 코스를 저장하고, 관심 장소나 여행 사진을 내 계정에서 관리할 수 있습니다.

**예상 질문과 답변**

**즉흥과 맞춤 여행의 차이는 무엇인가요?** 즉흥은 출발지 생략이 가능하고 기본 랜덤성이 100입니다. 맞춤은 출발지를 요구하고 요청한 카테고리 모드와 지역을 적용합니다. 맞춤의 서버 기본 랜덤성은 40입니다.

## 04. 시스템 아키텍처

- **핵심 내용** — 수집기는 DB를 채우고, 추천 서비스는 저장된 장소를 읽습니다
- **목적** — 외부 API의 지연이나 제한을 주 추천 흐름에서 분리한다.
- **입력** — 수집 옵션 또는 브라우저 HTTP 요청
- **내부 처리·호출 관계** — Runner에서 수집 → 정규화 → 저장. 웹은 Controller → Service → JPA Repository로 조회한다.
- **출력** — MySQL 장소 데이터와 Thymeleaf HTML 또는 JSON
- **한계** — Kakao 검색은 별도 사용자 출발지 검색 경로다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java](../../src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java) · run, 공급자 선택 및 수집 호출
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java](../../src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java) · generate, POST /api/courses/generate
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

**발표 대본**

왼쪽 수집기는 공공데이터를 공통 형식으로 바꿔 MySQL에 저장합니다. 오른쪽 사용자 서비스는 Controller와 Service, Repository를 거쳐 저장된 장소를 읽어 코스를 만듭니다. 관광 API에 일시 장애가 생겨도 기존 장소는 활용할 수 있고, 최신 정보는 별도로 다시 수집합니다.

**예상 질문과 답변**

**추천 버튼마다 관광 API를 호출하나요?** 수집기는 별도로 실행합니다. 코스 생성은 MySQL 후보를 조회합니다. 출발지 키워드 검색은 별도의 경로입니다.

## 05. 공공데이터 4종과 출발지 검색 API

- **핵심 내용** — 네 공공데이터 API로 장소 DB를 구축하고 Kakao Local로 출발지를 검색합니다.
- **목적** — 수집용 원천과 사용자 입력을 돕는 API를 구분한다.
- **입력** — 공급자 API 응답 또는 출발지 키워드
- **내부 처리·호출 관계** — 관광 원천은 공급자 DTO로 읽는다. 출발지 검색은 설정에 따라 Kakao REST 또는 DB를 사용한다.
- **출력** — 제출 장소 원천 네 종류, 출발지 후보
- **한계** — 이번 발표 제작에서는 외부 API를 새로 호출하지 않았다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증
- [src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java) · map, category
- [src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java](../../src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java) · 키워드 검색 REST 요청
- [src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java) · search, searchSavedPlaces
- [src/main/resources/application-demo.properties](../../src/main/resources/application-demo.properties) · demo 출발지 로컬 DB 검색 설정
- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수

**발표 대본**

왼쪽의 네 공공데이터 API는 공통 형식으로 변환해 MySQL에 저장했습니다. 제출 DB 복원 기준으로 장소는 395개입니다. 오른쪽의 Kakao Local은 키워드로 장소를 찾아 주소와 좌표를 얻고, 선택한 좌표로 출발지 직선거리를 계산합니다. API 키가 없거나 로컬 검색 모드이면 저장된 장소를 검색합니다.

**예상 질문과 답변**

**제출 데이터의 제공 기관과 API는 무엇인가요?** 한국관광공사 TourAPI와 부산광역시 명소·맛집·갈맷길입니다. 제출 SQL 복원 결과는 장소와 출처 각각 395건, 원천 공급자 네 곳입니다.

## 06. 공공데이터 API 수집 원리

- **핵심 내용** — HTTP 성공과 API 본문의 결과 코드를 각각 확인합니다
- **목적** — 큰 응답과 실패를 페이지 단위로 관리한다.
- **입력** — pageNo, numOfRows, lDongRegnCd=26, _type=json
- **내부 처리·호출 관계** — RestClient GET → DTO와 공급자 응답 검사 → Provider/Mapper → NormalizedPlace → importItems
- **출력** — 저장 또는 갱신 집계, import_runs 기록
- **한계** — 일시 오류는 제한적으로 재시도한다. 이미 저장된 페이지와 전체 작업 실패 기록은 구분한다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java](../../src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java) · run, 공급자 선택 및 수집 호출
- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java](../../src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java) · fetch, 부산 코드 확인
- [src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java](../../src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java) · map, 공급자 DTO 변환
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력

**발표 대본**

TourAPI에 인증키와 부산 지역 코드 26, 페이지 번호와 건수를 넣어 JSON을 요청합니다. HTTP 상태와 본문 결과 코드를 각각 확인하고, 일시 오류일 때 첫 요청을 포함해 최대 세 번 시도합니다. 응답은 DTO로 읽고 Mapper로 공통 장소 형식으로 바꿔 MySQL에 저장합니다. 요청한 건수를 채우거나 마지막 페이지에 도달하면 멈춥니다.

**예상 질문과 답변**

**어떤 응답 포맷을 파싱하나요?** 현재 관광 수집 클라이언트는 JSON을 요청합니다. TourAPI에는 _type=json, 부산시 API에는 resultType=json을 전달합니다. 과거 버스 응답 포맷은 현재 수집 경로에 포함되지 않습니다.

## 07. 데이터 정규화 및 통합

- **핵심 내용** — 이름 표기의 차이와 공급처 간 ID 충돌을 분리해 처리합니다
- **목적** — 공급자별 형식을 통일하되 잘못 합칠 위험을 줄인다.
- **입력** — 공급자별 이름, 주소, 좌표, 카테고리, 원천 ID
- **내부 처리·호출 관계** — 표시값과 비교용 문자열을 분리한다. 좌표를 파싱하고 부산 범위를 검증한다. 공급자+ID가 있으면 갱신하고 없으면 생성한다.
- **출력** — places, place_sources, place_merge_candidates
- **한계** — 좌표가 없는 자료와 소스 간 유사 후보는 검증이 필요하다. 이름이 같고 주소가 같거나 100m 이내일 때 후보를 기록한다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java](../../src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java) · contentid, title, mapx, mapy
- [src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java](../../src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java) · UC_SEQ, MAIN_TITLE, LAT, LNG
- [src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java](../../src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java) · 공통 장소 필드와 원천 정보
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java) · normalizeName, normalizeAddress
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거

**발표 대본**

TourAPI와 부산명소 API의 필드 이름이 달라서 먼저 NormalizedPlace라는 공통 형식으로 맞춥니다. 저장할 때 공급처와 외부 ID가 같으면 갱신하고, 새 원천 ID면 등록합니다. 정규화한 이름이 같으면서 주소가 일치하거나 좌표가 100미터 이내라면, 나중에 확인할 병합 후보로 남깁니다.

**예상 질문과 답변**

**외부 API마다 다른 필드명은 어떻게 맞추나요?** 공급자별 DTO로 받은 contentid나 UC_SEQ를 externalId에 넣고, 위경도와 카테고리도 동일한 NormalizedPlace 구조로 옮긴 뒤 저장합니다.

## 08. 데이터베이스 설계

- **핵심 내용** — 외부 ID를 따로 관리하면 출처와 라이선스를 유지할 수 있습니다
- **목적** — 화면용 대표 장소와 수집 원천의 변경을 독립적으로 관리한다.
- **입력** — 내부 장소 ID, 공급자, 원천 ID, 정규화 값
- **내부 처리·호출 관계** — FK와 UNIQUE로 중복을 방지하고, 실행 이력은 별도 테이블에 기록한다.
- **출력** — 장소와 출처 관계 및 소유권 기반 회원 데이터
- **한계** — 이전 버스 스키마와 현행 거리 기준의 차이는 슬라이드 12 학습 자료에서 설명한다.
- **추가 확인** — [전체 ERD](assets/diagrams/full-erd.md)의 V3/V4/V6/V8/V10/V11/V12 표기를 비교합니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/resources/db/migration/V4__create_trip_records_table.sql](../../src/main/resources/db/migration/V4__create_trip_records_table.sql) · 여행 기록과 회원 관계
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

**발표 대본**

places의 내부 ID에 여러 출처를 연결합니다. 출처는 공급처와 외부 ID를 묶어 중복 등록을 막습니다. 유사 장소는 두 장소의 ID와 판정 근거를 병합 후보에 남기고, 수집의 결과와 오류는 import_runs에서 따로 확인합니다.

**예상 질문과 답변**

**왜 places와 place_sources를 분리했나요?** 화면과 코스에는 안정적인 내부 장소 ID가 필요합니다. 출처에는 공급자 ID와 라이선스를 보관해 대표 장소와 원천 변경을 분리합니다.

## 09. 여행지 추천 알고리즘

- **핵심 내용** — 카테고리와 직선거리에 각각 가장 큰 가중치를 줍니다
- **목적** — 후보 선택 이유를 설명할 수 있는 점수로 만든다.
- **입력** — 출발지, 지역, 카테고리와 적용 모드, 장소 메타데이터
- **내부 처리·호출 관계** — DB 후보 최대 200 → 좌표·중복 검증 → Haversine → (30C+30L+15V+15Q)/90 → 점수 내림차순·거리·ID
- **출력** — 순위와 점수 근거, 거리, 제한 안내
- **한계** — 거리 점수 기준은 50,000m다. 실제 도로 거리, 여행 시간, 비용, 교통 연결은 점수에서 제외된다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

**발표 대본**

먼저 지역과 카테고리 모드로 DB 후보를 줄이고, 좌표가 유효한 후보를 비교합니다. 네 점수는 모두 0에서 100 사이입니다. 카테고리가 선호와 맞으면 100이고, 거리는 50킬로미터를 기준으로 멀어질수록 점수가 줄어듭니다. 위도와 경도 두 점 사이의 간격은 지구를 구로 보는 Haversine으로 구합니다. 후보 안에서 흔하지 않은 유형에 다양성 점수를 주고, 주소와 설명, 이미지 필드가 채워졌는지로 정보 품질을 봅니다. 설정값은 30, 30, 15, 15여서 네 점수의 가중 합을 90으로 나눕니다. 최종 후보는 점수, 거리, ID 순으로 정렬합니다. 입력한 시간과 예산은 저장이나 안내에 쓰이지만 실제 소요시간과 비용 자료가 없어서 추천 점수에 포함하지 않습니다. 이렇게 정렬한 후보를 다음 단계 룰렛에 넘깁니다.

**예상 질문과 답변**

**후보를 몇 개까지 조회하나요?** 기본 설정은 최대 200개입니다. 요청량에 따라 max(50, 요청 한도×10)을 구한 뒤 후보 상한으로 제한해 DB에 조회합니다.

### 추천 점수 계산 예

- **C(카테고리)** 선호가 비어 있거나 정규화한 카테고리가 선호에 포함되면 100점, 그 외에는 0점입니다.
- **L(거리)** 기본 상한 50,000m에서 `100 × (1 − min(거리, 50,000) / 50,000)`을 계산합니다. Haversine의 지구 반지름은 6,371km를 사용합니다.
- **V(다양성)** 전체 후보 수가 1 이하이면 100점입니다. 그 외에는 `100 × (1 − (같은 카테고리 후보 수 − 1) / 전체 후보 수)`입니다.
- **Q(정보 충실도)** 기본 60점에 주소가 있으면 20점, 설명과 이미지 URL 필드가 있으면 각각 10점을 더합니다. 이미지가 실제로 표시 가능한지는 별도 정책이 판단합니다.

가상 예시로 카테고리가 일치하고, 출발점에서 8km이며, 후보 20개 중 5개가 같은 카테고리이고, 주소와 설명이 있는 장소라면 C=100, L=84, V=80, Q=90입니다. 최종 결과는 `(30×100 + 30×84 + 15×80 + 15×90) / 90 = 89.67점`입니다.

## 10. 가중 랜덤 알고리즘

[오프라인 시뮬레이터](roulette-simulator.html)에서 랜덤성을 바꿔 첫 선택 확률을 확인할 수 있습니다. 네 가상 후보를 비교하며 역할 계수 D는 동일하게 둡니다.

- **핵심 내용** — 후보 범위는 넓어지고 추천 점수의 확률 격차는 줄어듭니다
- **목적** — 추천 품질을 반영하면서도 여러 장소를 발견하게 한다.
- **입력** — 가공된 후보 N, 추가 선택 수 K, 랜덤성 R, 점수 S, 역할과 시드
- **내부 처리·호출 관계** — R=0은 분기로 결정 선택. R>0은 P=min(N,K+ceil((N−K)R/100)), E=4−3.3R/100, W=max(1,S+1)^E×D. 구간 추첨 후 선택 장소 제거.
- **출력** — 중복 없는 장소 목록
- **한계** — 표는 첫 추첨만 설명한다. 선요청 카테고리·다양성 처리 이후 점수 내림차순의 네 가상 후보이며 D는 모두 동일하다.
- **추가 확인** — [확률 표와 검산](assets/charts/weighted-probabilities.md)에서 후보 수와 합계 100%를 재확인합니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

**발표 대본**

예시에는 점수가 90, 75, 60, 45인 네 장소가 있고 한 곳을 뽑습니다. 실제 서비스와 구분하기 위해 역할 조건을 모두 같게 두었습니다. 랜덤성이 0이면 이 풀에서 결정적으로 고릅니다. 25에서는 점수순 앞의 두 곳만, 50에서는 세 곳까지 들어옵니다. 범위는 남은 후보 수와 아직 뽑아야 할 수의 차이에 랜덤성을 곱해서 정합니다. 두 번째는 지수입니다. 지수가 크면 점수 차이가 선택 확률을 크게 벌립니다. 랜덤성이 높아지면 지수는 4에 가까운 값에서 0.7까지 낮아집니다. 최종 가중치는 추천 점수에 1을 더해 지수만큼 거듭제곱하고, 아직 등장하지 않은 역할이면 1.35를 곱합니다. 이 값을 이어 붙인 한 줄에서 임의 위치를 찍으면 구간이 긴 장소가 더 자주 선택됩니다. 한 번 선택한 후보는 목록에서 빼고 다음 선택에서 범위와 가중치를 다시 계산합니다. 같은 후보와 조건에 같은 시드를 주면 선택을 재현할 수 있습니다.

**예상 질문과 답변**

**랜덤성 0에서 확률은 어떻게 계산하나요?** 확률식을 호출하지 않고 결정적 선택 경로로 갑니다. 사전 카테고리 선택과 역할 후보 구성 이후 남은 후보에 적용됩니다.

## 11. 여행 코스 생성 및 방문 순서 최적화

- **핵심 내용** — 거리 제한 안에서 음식점과 같은 역할의 연속 방문을 줄입니다
- **목적** — 장소 선택과 방문 순서 결정을 분리한다.
- **입력** — 즉흥/맞춤, 출발지, 개수 1~5, 랜덤성, 조건
- **내부 처리·호출 관계** — generate → recommend → select → order → 응답. 기준 코스는 최근접 이웃, 후보 순서 비교는 최대 5!=120개.
- **출력** — 지도에 표시할 좌표·순번, 구간별 직선거리, 저장 토큰
- **한계** — 출발지 생략 시 첫 구간은 0m. 비교 대상은 선택된 장소와 허용 거리 범위로 한정한다.
- **그림 읽는 법** — S는 출발지, 실선은 선택한 방문 순서, 점선은 비교하는 구간입니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java](../../src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java) · generate, POST /api/courses/generate
- [src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java](../../src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java) · placeCount 1~5, randomness 0~100
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성

**발표 대본**

즉흥 여행은 출발지 생략이 가능하고 이때 부산 중심 설정값을 내부 기준으로만 사용합니다. 맞춤 여행은 출발지를 입력합니다. 두 방식 모두 후보를 점수화한 뒤 최대 다섯 곳을 선택합니다. 순서 단계에서는 먼저 가까운 장소부터 순서대로 가는 기준 코스를 만듭니다. 그다음 선택된 장소의 순열을 모두 비교하되, 기준 거리의 1.35배에 1킬로미터를 더한 범위만 봅니다. 음식점 연속, 같은 역할 연속, 전체 거리, 장소 ID 순으로 비교합니다. 이 결과를 지도에 방문 순서와 좌표로 표시합니다.

**예상 질문과 답변**

**출발지 없이 지도가 왜 정상적으로 나오나요?** 즉흥의 내부 기준 좌표는 후보 평가에만 쓰고 출발지 선택 여부를 false로 둡니다. 지도는 첫 추천 장소부터 방문 순서를 표시합니다.

## 12. 거리 계산 및 교통 정보의 한계

- **핵심 내용** — 두 좌표 사이의 지표면 최단 거리를 추천 점수와 방문 순서 계산에 사용합니다.
- **목적** — 현재 기능과 이전 개발 범위를 정확히 구분한다.
- **입력** — 장소 위경도, 이전 버전의 노선·정류장 정의
- **내부 처리·호출 관계** — 현행 추천은 Haversine과 순서만 계산한다. 버스 스키마는 Flyway V8~V9의 이력이다.
- **출력** — 직선거리, NOT_EVALUATED, 항목별 UNKNOWN
- **한계** — 이전 버스 검증 결과는 최신 실행 기능을 뒷받침하지 않는다.
- **추가 확인** — 이전 검증 문서의 버스 기능을 최신 버전의 시연 기능으로 인용하지 않습니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/resources/db/migration/V8__create_bus_transport_tables.sql](../../src/main/resources/db/migration/V8__create_bus_transport_tables.sql) · 이전 교통 테이블, FK 및 정차 순서
- [src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql](../../src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql) · 이전 버스 정류장 좌표 인덱스
- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수

**발표 대본**

현재 추천은 위도와 경도를 하버사인 공식에 넣어 두 지점의 직선거리를 계산합니다. 오른쪽 그림처럼 실제 이동은 도로와 대중교통망을 따릅니다. 현재 추천 점수에는 직선거리를 사용하며, 이동 시간과 교통비는 평가하지 않습니다.

**예상 질문과 답변**

**현재 앱이 버스를 직접 검색하거나 환승을 알려주나요?** 최신 코스 서비스는 버스 수집이나 그래프 탐색을 호출하지 않습니다. 스키마에는 역사적 CREATE TABLE이 남아 있으며, 기능을 시연할 때는 지도와 직선거리만 설명합니다.

## 13. 여행 코스 저장 및 여행 기록 관리

- **핵심 내용** — 여행 사진은 파일로 저장하고 DB에는 첨부 정보와 소유자를 기록합니다
- **목적** — 사용자가 생성 결과를 재조회하도록 하면서 데이터 중복과 변조를 줄인다.
- **입력** — 저장 토큰·제목, 장소 ID, 메모·첨부파일
- **내부 처리·호출 관계** — issue → consume → 코스/방문 장소 저장. 즐겨찾기는 복합 UNIQUE, 파일은 MIME·확장자·크기 확인과 UUID 파일명.
- **출력** — 회원 소유 코스, 즐겨찾기, 여행 기록
- **한계** — 토큰은 메모리에 30분 동안 보관하며 한 번 소비된다. 서버 재시작 시 미저장 토큰은 사라진다.
- **그림 읽는 법** — Spring Boot가 업로드를 검증하고, 이미지 파일은 저장 디렉터리에, 여행 기록과 첨부 정보는 MySQL에 저장합니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java](../../src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java) · issue, consume, 30분 TTL
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java](../../src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java) · store, load, validateOriginalFileName

**발표 대본**

코스 저장에는 30분 동안 유효한 일회용 토큰을 사용합니다. 서버가 만든 방문 순서와 저장 당시 장소 정보를 함께 보관합니다. 즐겨찾기는 회원과 장소 ID의 조합으로 중복을 막습니다. 여행 사진은 검증 후 파일로 저장하고, MySQL에는 여행 기록과 첨부 정보를 저장합니다.

**예상 질문과 답변**

**클라이언트가 장소 목록을 바꿔 저장할 수 있나요?** 저장 요청은 제목과 생성 토큰을 전달합니다. 서버가 토큰에 연결된 스냅샷을 소비해 방문 장소를 구성합니다. 토큰은 30분 안에 한 번만 사용할 수 있습니다.

## 14. 회원 인증 및 보안

- **핵심 내용** — BCrypt 해시, 세션 로그인, CSRF, 리소스 소유권을 함께 적용합니다
- **목적** — 회원 식별과 각 자료에 대한 소유권 확인을 분리한다.
- **입력** — 가입 폼, 로그인 자격 증명, 세션, 요청 ID와 CSRF 값
- **내부 처리·호출 관계** — MemberService.register, Security 설정, 사용자 조회, 서비스별 소유권 조건을 적용한다.
- **출력** — 회원 계정과 권한에 맞는 응답
- **한계** — BCrypt는 로그인 검증에 쓰는 단방향 해시다. 저장 코스 제목 수정은 버전 충돌도 처리한다.
- **그림 읽는 법** — Spring Security가 세션과 경로 접근 권한을 확인하고, 코스·여행 기록 서비스는 현재 회원을 조건으로 데이터를 조회합니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/member/service/MemberService.java](../../src/main/java/com/cityroulette/domain/member/service/MemberService.java) · register
- [src/main/java/com/cityroulette/global/security/SecurityConfig.java](../../src/main/java/com/cityroulette/global/security/SecurityConfig.java) · passwordEncoder, securityFilterChain
- [src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java](../../src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java) · loadUserByUsername
- [src/main/resources/db/migration/V3__create_members_table.sql](../../src/main/resources/db/migration/V3__create_members_table.sql) · 회원 고유 키
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment

**발표 대본**

비밀번호는 솔트를 적용한 BCrypt 해시로 저장하고 로그인 상태는 서버 세션에 유지합니다. 저장이나 삭제처럼 데이터를 바꾸는 요청은 CSRF 토큰을 검증합니다. Spring Security가 회원 경로의 접근을 제어하고, 코스와 여행 기록은 서비스에서 로그인한 회원의 데이터인지 확인합니다.

**예상 질문과 답변**

**비밀번호 해시를 복호화하나요?** BCrypt를 사용해 단방향 해시를 저장합니다. 로그인할 때 입력값을 해시와 비교해 확인합니다.

## 15. 서비스 시연

- **핵심 내용** — 코스를 두 번 생성한 뒤 지도와 저장 결과를 확인합니다
- **목적** — 데이터·추천·교통 한계·저장 기능을 하나의 사용자 흐름으로 보여준다.
- **입력** — demo DB의 출발지, 고정 조건, 랜덤성 0 및 100
- **내부 처리·호출 관계** — LIVE DEMO → 맞춤 조건 고정 → 0%·100% 생성 → 지도 → 로그인 및 저장 → 내 코스
- **출력** — 방문 순서와 저장 결과 확인
- **한계** — 두 결과가 항상 다르지는 않다. 현재 화면의 0·100 비교와 로그인 후 저장 캡처는 리허설 중 확보할 자료다.
- **추가 확인** — 같은 조건에서 랜덤성만 바꾼 두 화면과 저장된 코스 결과를 리허설에서 확보합니다.

**관련 클래스·메서드와 실제 경로**

- [docs/submission/final-demo-guide.md](../../docs/submission/final-demo-guide.md) · 로컬 시연 절차
- [src/main/resources/templates/home/index.html](../../src/main/resources/templates/home/index.html) · 메인 기능 링크
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [docs/submission/screenshots/places.png](../../docs/submission/screenshots/places.png) · 기존 제출 검증의 장소 목록 실화면

**발표 대본**

맞춤 코스에서 출발지, 지역, 카테고리, 장소 수를 고정합니다. 먼저 랜덤성 0%로 만들고, 100%로 다시 만들어 결과를 비교합니다. 100%에서도 점수는 반영되므로 같은 장소가 나올 수 있습니다. 지도에서 방문 순서를 보고, 로그인한 계정으로 저장한 뒤 내 코스에서 열어 봅니다.

**예상 질문과 답변**

**같은 조건에서 결과가 같으면 룰렛이 고장인가요?** 랜덤 결과가 반복될 수 있습니다. 0은 결정 선택이고 100은 여전히 점수 기반 추첨입니다. UI는 서버가 정한 결과로 애니메이션을 표시합니다.

## 16. 한계점 및 향후 개선 방향

- **핵심 내용** — 현재는 위치와 장소 특성을 중심으로 여행 후보를 제안합니다
- **목적** — 기능의 현재 범위와 개선 과제를 확인한다.
- **입력** — 수집된 위치와 텍스트, 사용자 조건
- **내부 처리·호출 관계** — 품질에 한계가 있는 필드는 안내하고 장소를 비교한다.
- **출력** — 개선 우선순위
- **한계** — 영업시간·휴무일, 실시간 교통, 선호 학습은 현재 범위 밖이다.
- **그림 읽는 법** — 공공데이터 통합과 위치 기반 추천은 구현 단계이고, 교통 경로 연동과 취향 학습은 향후 단계입니다.

**관련 클래스·메서드와 실제 경로**

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

**발표 대본**

현재는 누락과 중복 후보가 있는 부산 데이터를 사용하고, 방문 순서는 직선거리와 직접 입력한 조건을 바탕으로 정합니다. 앞으로는 장소 데이터를 정기적으로 갱신하고 실제 교통 경로를 연결하며, 취향 학습과 지역 확대를 검토할 수 있습니다.

**예상 질문과 답변**

**향후에 무엇을 가장 먼저 개선하겠습니까?** 먼저 결측 좌표, 원천 변경, 유사 장소 검토를 보강해 추천 후보의 신뢰도를 높이겠습니다. 영업시간과 이동 시간·요금은 검증할 데이터가 확보되면 별도로 연동할 수 있습니다.

## 17. 프로젝트 개발 결과 및 마무리

- **핵심 내용** — 통합 장소 DB, 설명 가능한 점수, 가중 추첨, 방문 순서 결정
- **목적** — 핵심 구현 성과와 검증 범위를 모아 설명한다.
- **입력** — 제출 SQL 복원 및 기존 테스트 기록
- **내부 처리·호출 관계** — 정규화, 점수화, 가중 추첨, 거리와 역할을 고려한 순서 비교를 연결한다.
- **출력** — 장소·출처 각 395건, 공급처 4곳, 2026-12-09 Gradle 실행 기록 기준 Java 테스트 258개 통과
- **한계** — 수치는 제출 검증 기록 기준이다. 이번 제작 중 API를 별도로 재호출하지 않았다.
- **추가 확인** — 슬라이드의 값과 실제 파일을 비교한 뒤 수정 이력에 확인 결과를 적습니다.

**관련 클래스·메서드와 실제 경로**

- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수
- [submission/TEST-RESULTS.md](../../submission/TEST-RESULTS.md) · Java 및 MySQL 검증 기록
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute
- [README.md](../../README.md) · 서비스 범위 및 실행 방법

**발표 대본**

공급처 네 곳에서 수집한 공개 장소 395건을 추천 점수, 가중치 기반 룰렛, 방문 순서 결정으로 연결했습니다. 기존 Java 테스트 258개가 모두 통과했습니다. 감사합니다.

**예상 질문과 답변**

**검증 수치는 어디서 확인할 수 있나요?** 제출 검증 기록에 최신 Java 테스트 258개 통과와 기존 MySQL에서 장소 및 출처 각 395건 복원 결과가 있습니다.

## A01. 데이터베이스 ERD

현행 핵심 테이블 9개를 공공데이터 수집, 여행 코스 관리, 회원 데이터 관리로 나눠 표시합니다. 병합 후보의 두 외래 키는 모두 `places`를 가리킵니다. 즐겨찾기의 복합 UNIQUE는 회원별 장소 중복을 막습니다. 저장 코스의 방문 장소는 `place_id`가 NULL이어도 저장 당시 장소 스냅샷을 보존합니다. `import_runs`는 독립 수집 이력입니다.

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거
- [src/main/resources/db/migration/V3__create_members_table.sql](../../src/main/resources/db/migration/V3__create_members_table.sql) · 회원 고유 키
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE
- [src/main/resources/db/migration/V4__create_trip_records_table.sql](../../src/main/resources/db/migration/V4__create_trip_records_table.sql) · 여행 기록과 회원 관계

## 참고. Flyway에 남은 교통 스키마

노선별 stop_sequence가 정류장 연결 순서를 구성합니다. 이 테이블을 호출하는 최신 버스 경로 서비스는 없습니다.

- [src/main/resources/db/migration/V8__create_bus_transport_tables.sql](../../src/main/resources/db/migration/V8__create_bus_transport_tables.sql) · 이전 교통 테이블, FK 및 정차 순서
- [src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql](../../src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql) · 이전 버스 정류장 좌표 인덱스
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

## A02. 가중 룰렛 알고리즘 계산 예시

가상 후보 A·B·C·D의 점수를 90·75·60·45점으로 두고, 동일한 다양성 계수로 첫 장소 한 곳의 선택 확률을 비교합니다. 랜덤성 100%에서 B의 누적 구간은 약 30.7%~57.8%이며 난수 52%는 이 구간에 들어갑니다.

| 랜덤성 | A (90점) | B (75점) | C (60점) | D (45점) |
| ---: | ---: | ---: | ---: | ---: |
| 0% | 100.0% | 0% | 0% | 0% |
| 25% | 63.9% | 36.1% | 0% | 0% |
| 50% | 48.9% | 32.0% | 19.1% | 0% |
| 75% | 37.6% | 28.6% | 20.5% | 13.3% |
| 100% | 30.7% | 27.1% | 23.2% | 19.0% |

0% 행은 이 예시의 결정적 선택 결과입니다. 나머지 행은 후보별 가중치를 가중치 합으로 나눈 뒤 소수점 첫째 자리로 반올림한 값입니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
