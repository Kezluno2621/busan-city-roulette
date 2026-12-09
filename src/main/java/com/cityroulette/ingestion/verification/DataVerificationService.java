package com.cityroulette.ingestion.verification;

import com.cityroulette.domain.place.repository.PlaceRepository;
import com.cityroulette.domain.place.repository.PlaceSourceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional(readOnly = true)
public class DataVerificationService {
    private final PlaceRepository places;
    private final PlaceSourceRepository sources;

    public DataVerificationService(PlaceRepository places, PlaceSourceRepository sources) {
        this.places = places;
        this.sources = sources;
    }

    public DataVerificationSnapshot snapshot() {
        return new DataVerificationSnapshot(places.count(), sources.count(),
                places.findByLatitudeIsNotNullAndLongitudeIsNotNull().size(),
                grouped(places.countByCategory()), grouped(places.countByDistrict()));
    }

    private Map<String, Long> grouped(List<Object[]> rows) {
        Map<String, Long> result = new LinkedHashMap<>();
        for (Object[] row : rows)
            result.put(row[0] == null ? "(UNKNOWN)" : row[0].toString(), (Long) row[1]);
        return result;
    }
}
