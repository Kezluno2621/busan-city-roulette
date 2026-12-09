package com.cityroulette.domain.course.controller;

import com.cityroulette.domain.course.dto.SavedCourseCreateRequest;
import com.cityroulette.domain.course.dto.SavedCoursePageResponse;
import com.cityroulette.domain.course.dto.SavedCourseResponse;
import com.cityroulette.domain.course.dto.SavedCourseTitleUpdateRequest;
import com.cityroulette.domain.course.service.SavedCourseService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import java.net.URI;
import java.security.Principal;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/** 회원이 생성한 저장 코스를 등록·조회·수정·삭제합니다. */
@RestController
@RequestMapping("/api/courses")
@Validated
public class SavedCourseController {
    private final SavedCourseService courses;

    public SavedCourseController(SavedCourseService courses) {
        this.courses = courses;
    }

    @PostMapping
    public ResponseEntity<SavedCourseResponse> save(
            @Valid @RequestBody SavedCourseCreateRequest request,
            Principal principal) {
        // 로그인 사용자 식별, 서버의 인증 정보 이용(client 임의 접근 X)
        SavedCourseResponse saved = courses.save(principal.getName(), request);
        return ResponseEntity
                .created(URI.create("/api/courses/" + saved.id()))
                .body(saved);
    }

    @GetMapping
    public SavedCoursePageResponse list( // 저장 코스 목록 조회
            @RequestParam(defaultValue = "0") @Min(0) int page,
            @RequestParam(defaultValue = "20") @Min(1) @Max(50) int size,
            @RequestParam(defaultValue = "") String title,
            Principal principal) {

        return courses.list(principal.getName(), page, size, title);
    }

    @GetMapping("/{id}") // 특정 코스 상세 조회
    public SavedCourseResponse detail(@PathVariable Long id, Principal principal) {
        return courses.findOne(principal.getName(), id);
    }

    @PatchMapping("/{id}") // 코스 제목 수정
    public SavedCourseResponse rename(
            @PathVariable Long id,
            @Valid @RequestBody SavedCourseTitleUpdateRequest request,
            Principal principal) {
        return courses.rename(principal.getName(), id, request);
    }

    @DeleteMapping("/{id}") // 코스 삭제
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        courses.delete(principal.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
