package com.cityroulette.ingestion.verification;

import com.cityroulette.domain.place.entity.Place;
import com.cityroulette.domain.place.entity.PlaceSource;
import com.cityroulette.domain.place.repository.PlaceMergeCandidateRepository;
import com.cityroulette.domain.place.repository.PlaceRepository;
import com.cityroulette.domain.place.repository.PlaceSourceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class DataVerificationServiceTest {
    @Autowired
    DataVerificationService service;
    @Autowired
    PlaceRepository places;
    @Autowired
    PlaceSourceRepository sources;
    @Autowired
    PlaceMergeCandidateRepository candidates;

    @Test
    void reportsPlaceAndSourceCounts() {
        candidates.deleteAll();
        sources.deleteAll();
        places.deleteAll();
        Place located = places
                .save(new Place("MANUAL", null, "부산시청", "관광지", "부산 연제구", "연제구", 35.1799, 129.0769, null, null));
        places.save(new Place("좌표 없는 장소", "문화시설", "부산", null, null, null));
        PlaceSource source = new PlaceSource(located, "TEST", "P1");
        source.synchronize(null, null, null, LocalDateTime.now(), null, null, null);
        sources.save(source);

        var result = service.snapshot();

        assertThat(result.places()).isEqualTo(2);
        assertThat(result.placeSources()).isEqualTo(1);
        assertThat(result.placesWithCoordinates()).isEqualTo(1);
    }
}
