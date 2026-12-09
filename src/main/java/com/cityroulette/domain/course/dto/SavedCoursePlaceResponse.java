package com.cityroulette.domain.course.dto;

import com.cityroulette.domain.recommendation.dto.RecommendationTransitStatus;
import java.util.List;

// 저장된 여행 코스를 조회할 때 코스에 포함된 개별 방문 장소의 정보를 전달
public record SavedCoursePlaceResponse(
        Long placeId,
        int visitOrder,
        String placeName,
        String category,
        String address,
        double latitude,
        double longitude,
        double recommendationScore,
        List<String> recommendationReasons,
        double distanceFromPreviousMeters,
        RecommendationTransitStatus transitVerificationStatus,
        List<String> dataLimitations,
        String imageUrl) {

    public SavedCoursePlaceResponse(
            Long placeId,
            int visitOrder,
            String placeName,
            String category,
            String address,
            double latitude,
            double longitude,
            double recommendationScore,
            List<String> recommendationReasons,
            double distanceFromPreviousMeters,
            RecommendationTransitStatus transitVerificationStatus,
            List<String> dataLimitations) {

        this(placeId, visitOrder, placeName, category, address, latitude, longitude, recommendationScore,
                recommendationReasons, distanceFromPreviousMeters, transitVerificationStatus,
                dataLimitations, null);
    }
}
