package com.cityroulette.domain.course.repository;

import com.cityroulette.domain.course.entity.SavedCoursePlace;
import org.springframework.data.jpa.repository.JpaRepository;

// SavedCourse Entity에 대한 기본적인 DB 접근 기능 제공
public interface SavedCoursePlaceRepository
        extends JpaRepository<SavedCoursePlace, Long> {
}
