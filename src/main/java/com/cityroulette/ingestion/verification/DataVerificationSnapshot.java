package com.cityroulette.ingestion.verification;

import java.util.Map;

/**
 * 장소 데이터를 점검할 때 사용하는 읽기 전용 통계 스냅샷이다.
 */
public record DataVerificationSnapshot(
        long places,
        long placeSources,
        long placesWithCoordinates,
        Map<String, Long> placesByCategory,
        Map<String, Long> placesByDistrict) {
}
