package com.cityroulette.ingestion.verification;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/** 명시적으로 켠 경우 적재 데이터의 상태를 확인합니다. */
@Component
@ConditionalOnProperty(name = "data.verification.enabled", havingValue = "true")
public class DataVerificationRunner implements ApplicationRunner {
    private static final Logger log = LoggerFactory.getLogger(DataVerificationRunner.class);
    private final DataVerificationService service;

    public DataVerificationRunner(DataVerificationService service) {
        this.service = service;
    }

    @Override
    public void run(ApplicationArguments args) {
        var value = service.snapshot();
        log.info("DATA_VERIFICATION tables places={} placeSources={}", value.places(), value.placeSources());
        log.info("DATA_VERIFICATION coordinates places={}", value.placesWithCoordinates());
        log.info("DATA_VERIFICATION placeCategories={}", value.placesByCategory());
        log.info("DATA_VERIFICATION placeDistricts={}", value.placesByDistrict());
    }
}
