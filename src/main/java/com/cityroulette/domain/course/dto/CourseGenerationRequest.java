package com.cityroulette.domain.course.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import com.cityroulette.domain.recommendation.dto.CategorySelectionMode;
import java.util.List;

// 사용자에게 입력받은 여행 조건을 전달하는 DTO
public record CourseGenerationRequest(
        // 출발지 정보
        Long originPlaceId,
        @DecimalMin("-90.0") @DecimalMax("90.0") Double originLatitude,
        @DecimalMin("-180.0") @DecimalMax("180.0") Double originLongitude,
        // 사용자 여행 조건
        @Size(max = 10) List<@Size(max = 100) String> categories,
        @Size(max = 50) String district,
        @Positive Integer availableMinutes,
        @PositiveOrZero Long budget,
        // 추천 알고리즘 조건
        @Min(0) @Max(100) Integer randomness,
        @Min(1) @Max(5) Integer placeCount,
        Long randomSeed,
        // 코스 생성 방식
        CategorySelectionMode categoryMode, // 카테고리 적용 방식
        CourseGenerationMode generationMode, // (즉흥/맞춤)
        // 이전 추천 결과 관리
        @Size(max = 50) List<Long> excludedPlaceIds) {

    /** 기존 테스트와 API 호출부가 사용하던 10개 인자 생성자를 유지한다. */
    public CourseGenerationRequest(
            Long originPlaceId, // 출발지 장소 ID
            Double originLatitude, // 위도
            Double originLongitude, // 경도
            List<String> categories, // 카테고리(관광지, 카페, 음식점, 문화시설..)
            String district, // 지역
            Integer availableMinutes, // 가용 시간
            Long budget, // 예산
            Integer randomness, // 랜덤성 지정
            Integer placeCount, // 여행 장소 수
            Long randomSeed) { // 랜덤 여행 난수 초기값
        this(originPlaceId, originLatitude, originLongitude, categories, district,
                availableMinutes, budget, randomness, placeCount, randomSeed,
                CategorySelectionMode.PREFERRED, CourseGenerationMode.PERSONALIZED, List.of());
    }
}
