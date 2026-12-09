package com.cityroulette.domain.course.dto;

import com.cityroulette.domain.recommendation.dto.RecommendationTransitStatus;
import java.util.List;

public record CoursePlaceDto( // 여행 코스 객체
        Long placeId, // 장소 id
        String placeName, // 장소명
        String category, // 카테고리
        String address, // 주소
        Double latitude, // 위도
        Double longitude, // 경도

        int sequence, // 방문 순서
        double recommendationScore, // 추천 점수
        List<String> recommendationReasons, // 추천 이유

        double distanceFromPreviousMeters, // 이전 지점 <-> 현재 추천 장소 직선 거리
        RecommendationTransitStatus transitVerificationStatus, // 교통 연결 검증 상태

        CourseEstimateStatus estimatedTimeStatus, // 소요 시간 추정 상태
        CourseEstimateStatus estimatedCostStatus, // 소요 비용 추정 상태
        List<String> dataLimitations, // 데이터 제약사항
        String imageUrl) { // 추천 장소 이미지 링크

    public CoursePlaceDto(
            Long placeId,
            String placeName,
            String category,
            String address,
            Double latitude,
            Double longitude,
            int sequence,
            double recommendationScore,
            List<String> recommendationReasons,
            double distanceFromPreviousMeters,
            RecommendationTransitStatus transitVerificationStatus,
            CourseEstimateStatus estimatedTimeStatus,
            CourseEstimateStatus estimatedCostStatus,
            List<String> dataLimitations) {

        this(placeId, placeName, category, address, latitude, longitude, sequence, recommendationScore,
                recommendationReasons, distanceFromPreviousMeters, transitVerificationStatus,
                estimatedTimeStatus, estimatedCostStatus, dataLimitations, null);
    }
}
