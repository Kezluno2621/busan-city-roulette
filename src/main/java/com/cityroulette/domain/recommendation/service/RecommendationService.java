package com.cityroulette.domain.recommendation.service;

import com.cityroulette.domain.place.service.PlaceCandidateService;
import com.cityroulette.domain.place.dto.NearbyPlaceDto;
import com.cityroulette.domain.recommendation.dto.RecommendationDto;
import com.cityroulette.domain.recommendation.dto.RecommendationResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class RecommendationService {

    private final PlaceCandidateService placeCandidateService;

    public RecommendationService(
            PlaceCandidateService placeCandidateService) {
        this.placeCandidateService = placeCandidateService;
    }

    public RecommendationResponse recommend(
            double latitude,
            double longitude,
            int availableMinutes,
            int stayMinutes,
            int candidateLimit) {
        List<NearbyPlaceDto> candidates = placeCandidateService
                .findNearestPlaces(
                        latitude, longitude, candidateLimit);
        if (candidates.isEmpty()) {
            return RecommendationResponse.notFound();
        }

        NearbyPlaceDto selected = candidates
                .get(
                        ThreadLocalRandom.current().nextInt(candidates.size()));
        RecommendationDto recommendation = new RecommendationDto(
                selected.id(),
                selected.externalId(),
                selected.name(),
                selected.category(),
                selected.address(),
                selected.latitude(),
                selected.longitude(),
                selected.distanceKm(),
                null,
                null,
                stayMinutes,
                null,
                availableMinutes,
                null,
                null,
                null,
                null,
                null,
                null,
                null);
        return RecommendationResponse.success(recommendation);
    }

}
