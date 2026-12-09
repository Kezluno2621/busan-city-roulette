package com.cityroulette.domain.place.service;

import com.cityroulette.domain.place.dto.PlaceDetailView;
import com.cityroulette.domain.place.dto.PlacePageResponse;
import com.cityroulette.domain.place.dto.PlaceSourceView;
import com.cityroulette.domain.place.repository.PlaceSourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class PlaceExplorerService {
    private final PlaceService places;
    private final PlaceSourceRepository sources;

    public PlaceExplorerService(PlaceService places, PlaceSourceRepository sources) {
        this.places = places;
        this.sources = sources;
    }

    public PlacePageResponse search(String category, String district, String keyword, int page, int size) {
        return places.searchPlaces(category, district, keyword, page, size);
    }

    public List<String> categories() {
        return places.getCategories();
    }

    public List<String> districts() {
        return places.getDistricts();
    }

    @Transactional(readOnly = true)
    public PlaceDetailView detail(Long id) {
        var place = places.getPlace(id);
        var sourceViews = sources.findByPlaceIdOrderByProviderAsc(id).stream().map(PlaceSourceView::from).toList();
        LocalDateTime synced = sourceViews
                .stream()
                .map(PlaceSourceView::lastSyncedAt)
                .filter(Objects::nonNull)
                .max(LocalDateTime::compareTo)
                .orElse(place.updatedAt());
        boolean hasCoordinates = place.latitude() != null && place.longitude() != null;
        return new PlaceDetailView(place, sourceViews, synced, hasCoordinates);
    }
}
