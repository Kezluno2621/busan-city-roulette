package com.cityroulette.domain.course.dto;

import java.time.Instant;
import java.util.List;

/**
 * 서버에서 생성한 여행 코스 결과를 클라이언트에 전달하는 DTO.
 */
public record CourseGenerationResponse(
        String courseTitle, // 생성한 코스 제목
        CourseOriginDto origin, // 출발지 정보
        Instant generatedAt, // 코스 생성 시각
        int requestedPlaceCount, // 요청한 추천 장소 개수
        int actualPlaceCount, // 서버가 실제로 생성한 추천 장소 개수
        List<CoursePlaceDto> places, // 실제 추천된 여행 장소의 목록
        boolean insufficientCandidates, // 추천 후보 장소가 부족했는지를 나타내는 변수
        String message, // 코스 생성 결과에 대한 사용자 안내 메시지
        List<String> dataLimitations, // 결과의 한계 전달
        String saveToken) { } // 생성한 코스를 저장할 때 사용하는 서버 발급 토큰

// record 각 구성요소는 final 로 관리 setter 제공 x
// 응답 객체 생성 + null -> 토큰 발급 -> 기존 데이터 유지라면서 토큰이 추가된 새로운 record 객체 반환