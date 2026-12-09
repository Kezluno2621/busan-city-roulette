package com.cityroulette.domain.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// 사용자가 생성한 여행 코스를 저장할 때 필요한 데이터를 서버에 전달하기 위한 dto + 검증
public record SavedCourseCreateRequest(
        @NotBlank @Size(max = 100) String title,
        @NotBlank @Size(max = 100) String generationToken) {
} // 발급한 토큰을 서버에 다시 저장하기 위한 토큰
