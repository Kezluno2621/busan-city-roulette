package com.cityroulette.domain.course.dto;

import java.util.List;

// 여행 코스 저장한 목록과 페이징에 필요한 정보 전달
public record SavedCoursePageResponse(
        List<SavedCourseSummaryResponse> content,
        int page,
        int size,
        long totalElements, // 조회 조건에 해당하는 전체 여행 저장 코스 개수
        int totalPages) {
}
