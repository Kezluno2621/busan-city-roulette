package com.cityroulette.domain.course.dto;

/** 화면에서 선택한 두 코스 생성 기능을 서버에서도 명확히 구분한다. */
// CourseGenerationService.java의 generate() 메서드에서 사용
public enum CourseGenerationMode {
    INSTANT, // 즉흥 룰렛 모드
    PERSONALIZED; // 맞춤 여행 모드(출발 장소 필요), 기본

    public static CourseGenerationMode defaultIfNull(CourseGenerationMode mode) {
        return mode == null ? PERSONALIZED : mode;
    }
}
