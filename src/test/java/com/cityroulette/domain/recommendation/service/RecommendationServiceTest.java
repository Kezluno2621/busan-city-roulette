package com.cityroulette.domain.recommendation.service;

import com.cityroulette.domain.place.service.PlaceCandidateService;
import com.cityroulette.domain.place.dto.NearbyPlaceDto;
import com.cityroulette.domain.recommendation.dto.RecommendationResponse;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class RecommendationServiceTest {

    private static final double LATITUDE = 35.1160;
    private static final double LONGITUDE = 128.9680;

    private final PlaceCandidateService placeCandidateService = mock(PlaceCandidateService.class);
    private final RecommendationService service = new RecommendationService(
            placeCandidateService);

    @Test
    void returnsNoRecommendationWhenCandidateListIsEmpty() {
        when(placeCandidateService.findNearestPlaces(LATITUDE, LONGITUDE, 3))
                .thenReturn(List.of());

        RecommendationResponse response = service
                .recommend(
                        LATITUDE, LONGITUDE, 180, 60, 3);

        assertThat(response.recommended()).isFalse();
        assertThat(response.recommendation()).isNull();
    }

    @Test
    void returnsPlaceWithoutInventedTravelValues() {
        when(placeCandidateService.findNearestPlaces(LATITUDE, LONGITUDE, 3))
                .thenReturn(List
                        .of(new NearbyPlaceDto(
                                7L, "external-7", "대체 추천 장소", "관광지", "부산광역시",
                                35.12, 129.01, 2.4)));

        RecommendationResponse response = service
                .recommend(
                        LATITUDE, LONGITUDE, 180, 60, 3);

        assertThat(response.recommended()).isTrue();
        verify(placeCandidateService).findNearestPlaces(LATITUDE, LONGITUDE, 3);
        assertThat(response.recommendation().name()).isEqualTo("대체 추천 장소");
        assertThat(response.recommendation().oneWayTransitMinutes()).isNull();
        assertThat(response.recommendation().payment()).isNull();
        assertThat(response.recommendation().stayMinutes()).isEqualTo(60);
    }

}
