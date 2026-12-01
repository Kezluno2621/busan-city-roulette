package com.cityroulette.domain.course.dto;

import java.time.LocalDateTime;
import java.util.List;
// 개별 장소를 포함한 여행 코스 전체 정보
public record SavedCourseResponse(
		Long id,
		String title,// 여행 코스 제목
		
		String originName, // 코스 출발지 이름
		double originLatitude,
        double originLongitude, 
        
        int requestedPlaceCount, // 코스 생성할 때 요청했던 추천 장소 개수
        int actualPlaceCount, // 실제로 생성된 추천 장소 개수
        int randomness, // 코스 저장 시 기록한 랜덤성 값
        Integer availableMinutes, // 여행 가능 시간
        Long budget, 
        
        CourseEstimateStatus estimateTimeStatus,
        CourseEstimateStatus estimateCostStatus,
        List<String> dataLimitations,
        
        List<SavedCoursePlaceResponse> places, // 저장된 여행 코스에 포함된 개별 방문 장소 목록
        LocalDateTime createdAt, // 저장 시각
        LocalDateTime updatedAt, // 마지막 수정 시각
        Long version) { // 버전(동시 수정 요청 방지)
	
}
