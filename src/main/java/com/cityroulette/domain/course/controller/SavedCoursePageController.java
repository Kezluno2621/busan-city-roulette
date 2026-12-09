package com.cityroulette.domain.course.controller;

import com.cityroulette.domain.course.dto.SavedCourseResponse;
import com.cityroulette.domain.course.dto.SavedCourseTitleUpdateRequest;
import com.cityroulette.domain.course.service.SavedCourseConflictException;
import com.cityroulette.domain.course.service.SavedCourseService;
import jakarta.servlet.http.HttpServletResponse;
import java.security.Principal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/** 회원의 저장 코스 목록과 여행 코스 페이지 요청 처리 */
@Controller
@RequestMapping("/my/courses")
public class SavedCoursePageController {
    private static final String DETAIL_VIEW = "course/detail";
    private final SavedCourseService courses;

    public SavedCoursePageController(SavedCourseService courses) {
        this.courses = courses;
    }

    @GetMapping
    public String list( // 저장 코스 목록 페이지 요청
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "") String title,
            Principal principal,
            Model model) {
        model.addAttribute("courses", courses.list(principal.getName(), Math.max(0, page), 12, title)); // 음수 방지 Math
        model.addAttribute("titleQuery", title);
        return "course/list";
    }

    @GetMapping("/{id}") // 저장 코스 상세 페이지 요청
    public String detail(@PathVariable Long id, Principal principal, Model model) {
        var course = loadDetail(id, principal, model);
        model.addAttribute("titleUpdate", new SavedCourseTitleUpdateRequest(course.title(), course.version()));
        return DETAIL_VIEW;
    }

    @PostMapping("/{id}/title")
    public String rename(
            @PathVariable Long id,
            @RequestParam String title,
            @RequestParam Long version,
            Principal principal,
            Model model,
            HttpServletResponse response) {
        if (title == null || title.isBlank() || title.length() > 100) {
            loadDetail(id, principal, model); // 유효성 검사 실패시
            model.addAttribute("titleError", "제목은 1~100자로 입력해주세요.");
            return DETAIL_VIEW;
        }
        try {
            courses
                    .rename(principal.getName(), id,
                            new SavedCourseTitleUpdateRequest(title, version));

            return "redirect:/my/courses/" + id; // 동일 POST 요청의 재전송을 줄이기 위해서

        } catch (SavedCourseConflictException exception) {
            loadDetail(id, principal, model);
            model.addAttribute("titleError", exception.getMessage());
            response.setStatus(HttpServletResponse.SC_CONFLICT); // 수정 충돌 HTTP 409
            // 응답 상태 코드나 헤더 등을 직접 설정
            // 상세 HTML 페이지와 오류 메시지를 함께 반환
            return DETAIL_VIEW;
        }
    }

    @PostMapping("/{id}/delete") // 코스 삭제 요청 처리
    public String delete(@PathVariable Long id, Principal principal) {
        courses.delete(principal.getName(), id);

        return "redirect:/my/courses"; // 동일 POST 요청의 재전송을 줄이기 위해서
    }

    private SavedCourseResponse loadDetail(Long id, Principal principal, Model model) {
        SavedCourseResponse course = courses.findOne(principal.getName(), id);
        model.addAttribute("course", course);
        // 공통 상세 조회 처리
        return course;
    }
}
