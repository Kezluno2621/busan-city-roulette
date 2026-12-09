# 교수님 예상 질문 46개

발표 중 질문을 받으면 슬라이드 번호의 답부터 말하고, 추가 질문이 들어오면 연결된 코드를 설명합니다.

## Q01. 왜 그냥 무작위로 추천하지 않았나요?

**슬라이드 02** · 지역과 거리, 선호 유형에 맞는 후보 안에서 추첨하면 무관한 후보를 줄이면서 새로운 장소를 제안할 수 있습니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q02. 즉흥과 맞춤 여행의 차이는 무엇인가요?

**슬라이드 03** · 즉흥은 출발지 생략이 가능하고 기본 랜덤성이 100입니다. 맞춤은 출발지를 요구하고 요청한 카테고리 모드와 지역을 적용합니다. 맞춤의 서버 기본 랜덤성은 40입니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한
- [src/main/resources/templates/recommendation/index.html](../../src/main/resources/templates/recommendation/index.html) · 즉흥·맞춤 입력과 지도 영역

## Q03. 추천 버튼마다 관광 API를 호출하나요?

**슬라이드 04** · 수집기는 별도로 실행합니다. 코스 생성은 MySQL 후보를 조회합니다. 출발지 키워드 검색은 별도의 경로입니다.

- [src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java](../../src/main/java/com/cityroulette/ingestion/place/runner/PlaceImportRunner.java) · run, 공급자 선택 및 수집 호출
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java) · search, searchSavedPlaces

## Q04. Controller, Service, Repository를 나눈 이유는 무엇인가요?

**슬라이드 04** · 요청 형식 검증, 추천과 코스 규칙, 데이터 접근을 서로 독립적으로 읽고 테스트할 수 있도록 나눴습니다.

- [src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java](../../src/main/java/com/cityroulette/domain/course/controller/CourseGenerationController.java) · generate, POST /api/courses/generate
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/test/java/com/cityroulette/domain/course/service/CourseGenerationServiceTest.java](../../src/test/java/com/cityroulette/domain/course/service/CourseGenerationServiceTest.java) · 코스 생성 회귀 테스트

## Q05. 제출 데이터의 제공 기관과 API는 무엇인가요?

**슬라이드 05** · 한국관광공사 TourAPI와 부산광역시 명소·맛집·갈맷길입니다. 제출 SQL 복원 결과는 장소와 출처 각각 395건, 원천 공급자 네 곳입니다.

- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수
- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증
- [src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/BusanGalmaetgilPlaceMapper.java) · map, category

## Q06. 푸디투어도 제출 장소로 저장하나요?

**슬라이드 05** · 푸디투어 응답을 읽고 미식 테마로 분류합니다. 장소 import는 PLACE만 저장하므로 푸디투어 테마는 제출 장소에서 제외됩니다.

- [src/main/java/com/cityroulette/ingestion/place/mapper/BusanFoodiePlaceMapper.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/BusanFoodiePlaceMapper.java) · map, THEME_CONTENT 분류
- [src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java](../../src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java) · 공통 필드와 PLACE / THEME_CONTENT
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

## Q07. 카카오 API의 역할은 무엇인가요?

**슬라이드 05** · 일반 설정에서 출발지의 키워드 검색에 Kakao Local을 사용합니다. demo의 로컬 검색은 저장된 장소 DB를 조회합니다. 지도 자체는 Leaflet입니다.

- [src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java](../../src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java) · 키워드 검색 REST 요청
- [src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/LocationSearchService.java) · search, searchSavedPlaces
- [src/main/resources/application-demo.properties](../../src/main/resources/application-demo.properties) · demo 출발지 로컬 DB 검색 설정
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성

## Q08. 어떤 응답 포맷을 파싱하나요?

**슬라이드 06** · 현재 관광 수집 클라이언트는 JSON을 요청합니다. TourAPI에는 _type=json, 부산시 API에는 resultType=json을 전달합니다. 과거 버스 응답 포맷은 현재 수집 경로에 포함되지 않습니다.

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증

## Q09. API 인증키는 어떻게 전달하나요?

**슬라이드 06** · 관광 수집은 서버 설정에서 서비스 키를 읽어 API 파라미터로 전달합니다. Kakao Local은 서버가 Authorization 헤더를 넣습니다. 화면에는 값이 필요 없습니다.

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증
- [src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java](../../src/main/java/com/cityroulette/integration/kakao/KakaoLocalApiClient.java) · 키워드 검색 REST 요청

## Q10. TourAPI에서 부산 데이터만 가져오는 기준은요?

**슬라이드 06** · 요청에 lDongRegnCd=26을 넣고, 수집 Provider가 응답 아이템의 지역값도 26인지 다시 검사합니다.

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java](../../src/main/java/com/cityroulette/ingestion/place/provider/TourApiDataProvider.java) · fetch, 부산 코드 확인

## Q11. HTTP 200이면 무조건 성공인가요?

**슬라이드 06** · HTTP 상태와 별개로 API의 본문 결과 코드와 구조를 검사합니다. 429와 5xx 같은 일시 오류는 제한적으로 다시 시도합니다.

- [src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java](../../src/main/java/com/cityroulette/integration/tourapi/TourismApiClient.java) · getBusanPlaces, 검증 및 재시도
- [src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java](../../src/main/java/com/cityroulette/integration/busan/BusanJsonApiClient.java) · getPage, 공급자 결과 코드와 JSON envelope 검증

## Q12. 언제 페이지 요청을 멈추나요?

**슬라이드 06** · 요청량을 채우거나 빈 응답이나 짧은 페이지, totalCount로 확인한 끝에 도달합니다. 페이지당 크기는 1~100으로 제한합니다.

- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect

## Q13. Dry-run에서 무엇을 볼 수 있나요?

**슬라이드 06** · 파싱과 정규화, 유효성 여부와 저장 예상 집계를 확인합니다. Dry-run에서는 장소와 실행 이력을 저장하지 않습니다.

- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

## Q14. 외부 API마다 다른 필드명은 어떻게 맞추나요?

**슬라이드 07** · 공급자별 DTO로 받은 contentid나 UC_SEQ를 externalId에 넣고, 위경도와 카테고리도 동일한 NormalizedPlace 구조로 옮긴 뒤 저장합니다.

- [src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java](../../src/main/java/com/cityroulette/integration/tourapi/dto/TourismPlaceDto.java) · contentid, title, mapx, mapy
- [src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java](../../src/main/java/com/cityroulette/integration/busan/dto/BusanAttractionItem.java) · UC_SEQ, MAIN_TITLE, LAT, LNG
- [src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java](../../src/main/java/com/cityroulette/ingestion/place/provider/ProviderMappingSupport.java) · map, 공급자 DTO 변환
- [src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java](../../src/main/java/com/cityroulette/ingestion/place/dto/NormalizedPlace.java) · 공통 필드와 PLACE / THEME_CONTENT

## Q15. 원본 이름과 정규화 이름을 왜 따로 저장하나요?

**슬라이드 07** · 표시에는 사용자가 알아보기 쉬운 이름이 필요하고, 비교에는 공백과 기호, 대소문자 차이를 줄인 문자열이 필요합니다.

- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceTextNormalizer.java) · normalizeName, normalizeAddress
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

## Q16. 좌표 파싱에 실패하면 어떻게 하나요?

**슬라이드 07** · 부산 범위를 벗어나거나 숫자로 바꿀 수 없는 좌표는 null로 정리합니다. 좌표 값이 필요한 추천 후보에서 제외됩니다.

- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory

## Q17. 다른 기관이 같은 숫자 ID를 쓰면 충돌하지 않나요?

**슬라이드 07** · place_sources의 유일성은 provider와 external_id를 함께 봅니다. places의 과거 전역 external_id UNIQUE는 V12에서 정리했습니다.

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql](../../src/main/resources/db/migration/V12__scope_legacy_place_external_id_by_source.sql) · 전역 external_id UNIQUE 제거

## Q18. 서로 다른 기관이 동일 장소를 제공하면 바로 합치나요?

**슬라이드 07** · 이름을 정규화한 값이 같고 주소가 같거나, 이름이 같으면서 좌표가 100m 이내일 때 검토 후보를 기록합니다. 자동 병합은 하지 않습니다.

- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력

## Q19. 왜 places와 place_sources를 분리했나요?

**슬라이드 08** · 화면과 코스에는 안정적인 내부 장소 ID가 필요합니다. 출처에는 공급자 ID와 라이선스를 보관해 대표 장소와 원천 변경을 분리합니다.

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason

## Q20. 수집 기록은 어디에 남나요?

**슬라이드 08** · import_runs는 공급자별 실행 상태와 집계를 저장합니다. 장소의 현재 상태와 수집 실행 기록을 별도로 확인할 수 있습니다.

- [src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql](../../src/main/resources/db/migration/V6__create_place_sources_and_import_runs.sql) · 출처와 중복 후보, 수집 이력
- [src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceCollectionService.java) · inspect, collect

## Q21. 후보를 몇 개까지 조회하나요?

**슬라이드 09** · 기본 설정은 최대 200개입니다. 요청량에 따라 max(50, 요청 한도×10)을 구한 뒤 후보 상한으로 제한해 DB에 조회합니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory
- [src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java](../../src/main/java/com/cityroulette/domain/place/repository/PlaceRepository.java) · findRecommendationCandidates
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한

## Q22. 카테고리 적용 모드가 어떻게 다른가요?

**슬라이드 09** · ONLY면 지정 카테고리를 DB에서 필터링합니다. PREFERRED와 REQUIRED는 원하는 역할을 먼저 담는 로직을 사용합니다. 후보가 부족하면 모두 담긴다고 보장할 수 없습니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationCandidateFilter.java) · select, normalizeCategory
- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

## Q23. 추천 점수 가중치는 왜 90으로 나누나요?

**슬라이드 09** · 카테고리 30, 거리 30, 다양성 15, 정보 품질 15를 합하면 90입니다. 항목을 각각 0~100으로 평가해 가중 평균을 구합니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한

## Q24. 거리와 품질 점수는 어떻게 정하나요?

**슬라이드 09** · 거리는 50km를 기준으로 직선거리가 멀어질수록 감소합니다. 정보 품질은 기본 60에서 주소 20, 설명 10, 이미지 필드 10을 더합니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한

## Q25. Haversine은 무엇을 계산하나요?

**슬라이드 09** · 두 위경도로 지구 표면의 대권 거리를 구합니다. 코드에서는 지구 반지름 6,371km를 쓰고 필요한 곳에서 미터로 변환합니다. 도로 주행 거리와는 다를 수 있습니다.

- [src/main/java/com/cityroulette/global/util/DistanceCalculator.java](../../src/main/java/com/cityroulette/global/util/DistanceCalculator.java) · calculateKm, 지구 반지름 6371km
- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute

## Q26. 시간과 예산은 점수나 필터에 들어가나요?

**슬라이드 09** · 요청에서 입력받고 제한 안내와 저장에 사용합니다. 실제 소요시간이나 비용을 계산할 데이터가 없어 추천 점수와 방문 순서는 이 값으로 계산하지 않습니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete

## Q27. 추천 후보에 교통 가중치가 있나요?

**슬라이드 09** · 현재 점수는 카테고리·거리·다양성·품질의 네 항목입니다. DTO의 교통 상태는 NOT_EVALUATED이며 교통 점수 포함 여부는 false입니다.

- [src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java](../../src/main/java/com/cityroulette/domain/recommendation/service/RecommendationScorer.java) · score, dataQuality
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces

## Q28. 랜덤성 0에서 확률은 어떻게 계산하나요?

**슬라이드 10** · 확률식을 호출하지 않고 결정적 선택 경로로 갑니다. 사전 카테고리 선택과 역할 후보 구성 이후 남은 후보에 적용됩니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q29. 랜덤성을 높이면 무엇이 바뀌나요?

**슬라이드 10** · 앞 순위만 보던 후보 범위가 넓어집니다. 동시에 지수 E가 내려가 점수 차이가 가중치에 미치는 효과가 줄어듭니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q30. 랜덤성 100은 균등 추첨인가요?

**슬라이드 10** · E는 0.7로 남고 새 역할 가중치도 적용될 수 있습니다. 점수가 높은 장소가 여전히 더 높은 확률을 가질 수 있습니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q31. 새 카테고리 역할을 1.35배로 주면 확률도 꼭 35%p 늘어나나요?

**슬라이드 10** · 1.35는 선택 가중치에 곱합니다. 확률은 그 가중치를 전체 합으로 나눠 구하므로 확률 증가량은 다른 후보의 가중치에 따라 달라집니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q32. 같은 시드인데 결과가 달라질 수 있나요?

**슬라이드 10** · 후보와 입력, 순서가 같아야 동일한 결과를 재현합니다. 수집으로 후보가 바뀌면 같은 시드를 넣어도 결과가 달라질 수 있습니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

## Q33. 중복 없이 여러 장소를 어떻게 뽑나요?

**슬라이드 10** · 먼저 장소 ID 중복을 제거합니다. 선택한 후보를 그다음 추첨 풀에서 제거하므로 한 코스 안에서 같은 ID를 다시 뽑지 않습니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight

## Q34. 출발지 없이 지도가 왜 정상적으로 나오나요?

**슬라이드 11** · 즉흥의 내부 기준 좌표는 후보 평가에만 쓰고 출발지 선택 여부를 false로 둡니다. 지도는 첫 추천 장소부터 방문 순서를 표시합니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/resources/static/js/course/saved-map.js](../../src/main/resources/static/js/course/saved-map.js) · 저장 코스 좌표로 Leaflet 지도 구성

## Q35. 방문 순서는 항상 최단인가요?

**슬라이드 11** · 이미 뽑힌 최대 다섯 곳의 순열만 봅니다. 최근접 기준의 1.35배 + 1km 허용 범위에서 연속 음식점 수를 먼저 줄이고 직선거리를 비교합니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseOrderingService.java) · order, nearestNeighbor, permute
- [src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java](../../src/main/java/com/cityroulette/domain/course/dto/CourseGenerationRequest.java) · placeCount 1~5, randomness 0~100
- [src/main/resources/application.properties](../../src/main/resources/application.properties) · 추천 가중치, 수집 및 코스 제한

## Q36. 현재 앱이 버스를 직접 검색하거나 환승을 알려주나요?

**슬라이드 12** · 최신 코스 서비스는 버스 수집이나 그래프 탐색을 호출하지 않습니다. 스키마에는 역사적 CREATE TABLE이 남아 있으며, 기능을 시연할 때는 지도와 직선거리만 설명합니다.

- [src/main/resources/db/migration/V8__create_bus_transport_tables.sql](../../src/main/resources/db/migration/V8__create_bus_transport_tables.sql) · 이전 교통 테이블, FK 및 정차 순서
- [src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql](../../src/main/resources/db/migration/V9__index_bus_stop_coordinates.sql) · 이전 버스 정류장 좌표 인덱스
- [src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java](../../src/main/java/com/cityroulette/domain/course/service/CourseGenerationService.java) · generate, resolveOrigin, applyRecentExclusions, buildCoursePlaces
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations

## Q37. 클라이언트가 장소 목록을 바꿔 저장할 수 있나요?

**슬라이드 13** · 저장 요청은 제목과 생성 토큰을 전달합니다. 서버가 토큰에 연결된 스냅샷을 소비해 방문 장소를 구성합니다. 토큰은 30분 안에 한 번만 사용할 수 있습니다.

- [src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java](../../src/main/java/com/cityroulette/domain/course/service/GeneratedCourseRegistry.java) · issue, consume, 30분 TTL
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

## Q38. 장소가 바뀐 뒤에도 이전 코스의 방문 순서를 볼 수 있나요?

**슬라이드 13** · 저장 시 순서와 이름, 주소, 좌표 등 필요한 정보를 스냅샷으로 남깁니다. V10에서는 원래 장소 FK가 삭제되면 그 FK를 null로 둡니다.

- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/resources/db/migration/V10__create_saved_courses.sql](../../src/main/resources/db/migration/V10__create_saved_courses.sql) · 코스와 방문 장소 관계, 복합 UNIQUE

## Q39. 즐겨찾기를 두 번 추가하면 어떻게 되나요?

**슬라이드 13** · 서비스는 이미 연결된 회원과 장소인지 확인하고, DB의 member_id와 place_id 복합 UNIQUE도 중복 행을 제한합니다.

- [src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java](../../src/main/java/com/cityroulette/domain/favorite/service/PlaceFavoriteService.java) · add, list, remove
- [src/main/resources/db/migration/V11__create_place_favorites.sql](../../src/main/resources/db/migration/V11__create_place_favorites.sql) · 회원과 장소 FK 및 복합 UNIQUE

## Q40. 첨부사진은 DB BLOB으로 들어가나요?

**슬라이드 13** · 파일은 지정 디렉터리에 저장하고 DB는 첨부 메타데이터를 기록합니다. 저장 단계에서 확장자와 MIME 및 크기를 확인하고 UUID 파일명을 사용합니다.

- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java](../../src/main/java/com/cityroulette/domain/trip/service/FileStorageService.java) · store, load, validateOriginalFileName
- [src/main/resources/db/migration/V4__create_trip_records_table.sql](../../src/main/resources/db/migration/V4__create_trip_records_table.sql) · 여행 기록과 회원 관계

## Q41. 비밀번호 해시를 복호화하나요?

**슬라이드 14** · BCrypt를 사용해 단방향 해시를 저장합니다. 로그인할 때 입력값을 해시와 비교해 확인합니다.

- [src/main/java/com/cityroulette/global/security/SecurityConfig.java](../../src/main/java/com/cityroulette/global/security/SecurityConfig.java) · passwordEncoder, securityFilterChain
- [src/main/java/com/cityroulette/domain/member/service/MemberService.java](../../src/main/java/com/cityroulette/domain/member/service/MemberService.java) · register
- [src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java](../../src/main/java/com/cityroulette/global/security/CustomUserDetailsService.java) · loadUserByUsername

## Q42. 다른 회원 코스의 ID를 알면 볼 수 있나요?

**슬라이드 14** · 인증한 계정과 리소스 소유자가 일치하는 조건으로 조회합니다. URL의 ID만으로 조회하도록 두지 않았습니다.

- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete
- [src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java](../../src/main/java/com/cityroulette/domain/trip/service/TripRecordService.java) · create, findOne, loadAttachment
- [src/main/java/com/cityroulette/global/security/SecurityConfig.java](../../src/main/java/com/cityroulette/global/security/SecurityConfig.java) · passwordEncoder, securityFilterChain

## Q43. CSRF와 소유권 확인이 같은 역할인가요?

**슬라이드 14** · CSRF는 로그인 상태를 악용한 외부 요청을 막는 보호입니다. 소유권 조건은 인증된 사용자가 해당 리소스를 사용할 자격이 있는지 확인합니다.

- [src/main/java/com/cityroulette/global/security/SecurityConfig.java](../../src/main/java/com/cityroulette/global/security/SecurityConfig.java) · passwordEncoder, securityFilterChain
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave
- [src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java](../../src/main/java/com/cityroulette/domain/course/service/SavedCourseService.java) · save, owned, rename, delete

## Q44. 같은 조건에서 결과가 같으면 룰렛이 고장인가요?

**슬라이드 15** · 랜덤 결과가 반복될 수 있습니다. 0은 결정 선택이고 100은 여전히 점수 기반 추첨입니다. UI는 서버가 정한 결과로 애니메이션을 표시합니다.

- [src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java](../../src/main/java/com/cityroulette/domain/course/service/CourseCandidateSelector.java) · select, addRequestedCategories, deterministicChoice, randomChoice, randomWeight
- [src/main/resources/static/js/course/roulette.js](../../src/main/resources/static/js/course/roulette.js) · bindCourseGeneration, createRequestBody, animateSelection, bindCourseSave

## Q45. 향후에 무엇을 가장 먼저 개선하겠습니까?

**슬라이드 16** · 먼저 결측 좌표, 원천 변경, 유사 장소 검토를 보강해 추천 후보의 신뢰도를 높이겠습니다. 영업시간과 이동 시간·요금은 검증할 데이터가 확보되면 별도로 연동할 수 있습니다.

- [src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java](../../src/main/java/com/cityroulette/ingestion/place/mapper/PlaceCoordinateNormalizer.java) · normalize, isValidBusan
- [src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java](../../src/main/java/com/cityroulette/ingestion/place/PlaceImportService.java) · importItems, synchronize, recordCandidates, matchReason
- [src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java](../../src/main/java/com/cityroulette/domain/recommendation/service/PersonalizedRecommendationService.java) · recommend, choose, scoreOrder, globalLimitations

## Q46. 검증 수치는 어디서 확인할 수 있나요?

**슬라이드 17** · 제출 검증 기록에 Java 259개 통과와 MySQL에서 장소 및 출처 각 395건 복원 결과가 있습니다. 기존 334개는 과거 발표 문서 수치입니다.

- [submission/TEST-RESULTS.md](../../submission/TEST-RESULTS.md) · Java 및 MySQL 검증 기록
- [submission/db/README.md](../../submission/db/README.md) · 제출 SQL 복원과 장소·출처 수
- [docs/submission/presentation/final-presentation-script.md](../../docs/submission/presentation/final-presentation-script.md) · 기존 10장 대본
