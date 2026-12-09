package com.cityroulette.domain.recommendation.service;

import com.cityroulette.domain.recommendation.config.RecommendationWeights;
import com.cityroulette.domain.recommendation.config.RecommendationSettings;
import com.cityroulette.domain.place.entity.Place;
import com.cityroulette.domain.recommendation.dto.RecommendationScoreBreakdown;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;

/** 추천 후보의 검증 가능한 요소만 가중 평균해 0~100점으로 환산한다. */
@Component
public class RecommendationScorer {
    private final RecommendationWeights weights;
    private final RecommendationSettings settings;
    private final RecommendationCandidateFilter categories;

    public RecommendationScorer(
            RecommendationWeights weights,
            RecommendationSettings settings,
            RecommendationCandidateFilter categories) {
        this.weights = weights;
        this.settings = settings;
        this.categories = categories;
    }

    /** 선호 카테고리, 직선거리, 후보 유형의 분포, 정보 충실도로 추천 점수를 계산한다. */
    public ScoredCandidate score(
            Place place,
            double distanceMeters,
            Set<String> preferred,
            Map<String, Long> categoryCounts,
            int candidateCount) {
        String normalizedCategory = categories.normalizeCategory(place.getCategory());
        double category = preferred.isEmpty() || preferred.contains(normalizedCategory) ? 100 : 0;
        double maximumDistance = settings.limits().maxDistanceMeters();
        double distance = clamp(100 * (1 - Math.min(distanceMeters, maximumDistance) / maximumDistance));

        // 후보 중 이미 많이 등장한 카테고리일수록 다양성 점수가 낮다.
        long count = categoryCounts.getOrDefault(normalizedCategory, 1L);
        double diversity = candidateCount <= 1 ? 100
                : clamp(100 * (1 - (count - 1.0) / candidateCount));
        double quality = dataQuality(place);

        double numerator = category * weights.category() + distance * weights.distance()
                + diversity * weights.diversity() + quality * weights.dataQuality();
        double denominator = weights.category() + weights.distance()
                + weights.diversity() + weights.dataQuality();
        double total = denominator == 0 ? 0 : round(numerator / denominator);
        return new ScoredCandidate(place, distanceMeters, total,
                new RecommendationScoreBreakdown(round(category), round(distance), round(diversity),
                        round(quality), 0, false));
    }

    private double dataQuality(Place place) {
        double score = 60;
        if (present(place.getAddress()))
            score += 20;
        if (present(place.getDescription()))
            score += 10;
        if (present(place.getImageUrl()))
            score += 10;
        return clamp(score);
    }

    private boolean present(String value) {
        return value != null && !value.isBlank();
    }

    private double clamp(double value) {
        return Math.max(0, Math.min(100, value));
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public record ScoredCandidate(
            Place place,
            double distanceMeters,
            double score,
            RecommendationScoreBreakdown breakdown) {
    }
}
