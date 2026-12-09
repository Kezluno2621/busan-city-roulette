package com.cityroulette.domain.course.repository;

import com.cityroulette.domain.member.entity.Member;
import com.cityroulette.domain.course.entity.SavedCourse;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

// 사용자가 저장한 여행 코스에 대한 데이터베이스 접근을 담당
public interface SavedCourseRepository
        extends JpaRepository<SavedCourse, Long> {
    // JpaRepository 기본적인 DB 접근 기능 제공
    Page<SavedCourse> findByMemberAndTitleContainingIgnoreCase(
            Member member,
            String title,
            Pageable pageable);

    // 메서드 분석하여 쿼리 자동으로 구성
    @EntityGraph(attributePaths = { "places", "places.place" })
    Optional<SavedCourse> findByIdAndMember(Long id, Member member);
}
