package com.cityroulette.domain.course.controller;

import com.cityroulette.domain.place.service.PlaceCoordinatesMissingException;
import com.cityroulette.domain.place.service.PlaceNotFoundException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/** 여행 코스 생성 요청 오류를 API 오류 응답으로 변환 후 공통된 방식으로 JSON 처리 */
// @RestControllerAdvice 예외 처리 로직 분리 공통된 방식으로 REST API 오류 응답 반환
@RestControllerAdvice(assignableTypes = CourseGenerationController.class)
public class CourseApiExceptionHandler {
    @ExceptionHandler(PlaceNotFoundException.class)
    public ResponseEntity<Map<String, Object>> notFound(
            PlaceNotFoundException exception) {

        return error(
                HttpStatus.NOT_FOUND,
                exception.getMessage());
    } // 장소가 존재하지 않을 떄 404 ERROR

    @ExceptionHandler(PlaceCoordinatesMissingException.class)
    public ResponseEntity<Map<String, Object>> missingCoordinates(
            PlaceCoordinatesMissingException exception) {

        return error(
                HttpStatus.UNPROCESSABLE_ENTITY,
                exception.getMessage());
    } // 좌표 정보가 부족할 때 422 ERROR

    @ExceptionHandler({
            IllegalArgumentException.class,
            MethodArgumentNotValidException.class
    })
    public ResponseEntity<Map<String, Object>> badRequest(
            Exception exception) {

        return error(
                HttpStatus.BAD_REQUEST,
                "코스 생성 요청값을 확인해주세요.");
    } // 입력값이 잘못 됐을 때 400 ERROR

    private ResponseEntity<Map<String, Object>> error(
            HttpStatus status,
            String message) {

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("status", status.value());
        body.put("error", status.getReasonPhrase());
        body.put("message", message);

        return ResponseEntity.status(status).body(body);
    } // 오류 발생 시 공통 오류 응답 생성기

}
