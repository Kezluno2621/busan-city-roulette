package com.cityroulette.ingestion.place.dto;

import java.time.LocalDateTime;

/**
 * 관광 공급자별 Mapper가 만든 장소 데이터입니다. 정규화된 검색값과 원천 식별자, 출처와 이용 조건을 보존합니다.
 */
public record NormalizedPlace(
        String provider,
        String externalId,
        String name,
        String normalizedName,
        String category,
        String address,
        String normalizedAddress,
        String district,
        Double latitude,
        Double longitude,
        String description,
        String imageUrl,
        String sourceUrl,
        String sourceCategory,
        LocalDateTime sourceModifiedAt,
        String contentLicense,
        String imageLicense,
        String attribution) {

}
