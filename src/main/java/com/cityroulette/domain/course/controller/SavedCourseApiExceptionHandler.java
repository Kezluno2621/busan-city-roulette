package com.cityroulette.domain.course.controller;

import com.cityroulette.domain.course.service.InvalidGeneratedCourseException;
import com.cityroulette.domain.course.service.SavedCourseConflictException;
import com.cityroulette.domain.course.service.SavedCourseNotFoundException;
import jakarta.validation.ConstraintViolationException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

/** 저장 코스 API의 조회·저장 오류를 응답으로 변환합니다. */
@RestControllerAdvice(assignableTypes = SavedCourseController.class)
public class SavedCourseApiExceptionHandler {

    @ExceptionHandler(SavedCourseNotFoundException.class)
    ResponseEntity<Map<String, Object>> notFound(RuntimeException exception) {
        return error(HttpStatus.NOT_FOUND, exception.getMessage());
    } // 저장 코스를 찾을 수 없을 때 404 ERROR

    @ExceptionHandler(SavedCourseConflictException.class)
    ResponseEntity<Map<String, Object>> conflict(RuntimeException exception) {
        return error(HttpStatus.CONFLICT, exception.getMessage());
    } // 데이터 충돌할 때 409 error

    @ExceptionHandler(InvalidGeneratedCourseException.class)
    ResponseEntity<Map<String, Object>> invalidToken(RuntimeException exception) {
        return error(HttpStatus.BAD_REQUEST, exception.getMessage());
    } // 잘못된 저장 토큰일 때(임의 변경 금지) 400 ERROR

    @ExceptionHandler({
            IllegalArgumentException.class,
            MethodArgumentNotValidException.class,
            ConstraintViolationException.class
    })
    ResponseEntity<Map<String, Object>> badRequest(Exception exception) {
        return error(
                HttpStatus.BAD_REQUEST,
                "저장 코스 요청값을 확인해주세요.");
    } // 입력 값이 잘못 되었을 때 400 ERROR

    private ResponseEntity<Map<String, Object>> error(
            HttpStatus status,
            String message) {

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);

        return ResponseEntity.status(status).body(body);
    }
}
