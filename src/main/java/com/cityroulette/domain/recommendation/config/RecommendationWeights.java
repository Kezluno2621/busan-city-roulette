package com.cityroulette.domain.recommendation.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

/** 추천 점수의 평가 요소별 가중치를 설정한다. */
@ConfigurationProperties(prefix = "recommendation.weights")
public record RecommendationWeights(
        @DefaultValue("30") double category,
        @DefaultValue("30") double distance,
        @DefaultValue("15") double diversity,
        @DefaultValue("15") double dataQuality) {
}
