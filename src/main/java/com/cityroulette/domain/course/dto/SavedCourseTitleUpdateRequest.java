package com.cityroulette.domain.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

// 사용자가 기존에 저장한 여행 코스의 제목을 수정할 때 필요한 데이터
public record SavedCourseTitleUpdateRequest(
        @NotBlank @Size(max = 100) String title,
        @NotNull @PositiveOrZero Long version) {
}
