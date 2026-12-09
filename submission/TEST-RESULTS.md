# 최종 테스트 결과

| 항목 | 확인 결과 |
| --- | --- |
| Java 17 Gradle clean build | JUnit/Spring 259개 통과, 실패·오류·건너뜀 0 |
| 저장 코스 지도 | Node.js 테스트 3개 통과 |
| 제출 SQL 실제 MySQL 복원 | 새 임시 MySQL 8.0.46에서 Flyway V1~V12와 장소·출처 각 395건 검증 |
| 사용자 정보 제외 | 회원, 저장 코스, 즐겨찾기, 여행기록 각 0건 |
| 데이터 무결성 | 출처 외래 키 고아와 원천 키 중복 각 0건 |
| 서버 스모크 테스트 | 임시 MySQL에 연결한 Spring Boot 홈 HTTP 200, 장소 API 총 395건 |

[공개 장소 목록](../docs/submission/screenshots/places.png)은 최종 시연 환경의 Chrome에서 캡처했다. 최종 제출 파일 검증에는 자동화 테스트와 실제 MySQL 복원 결과를 사용했다.

## 2026-12-09 소스 정리 후 회귀 검증

Java 17에서 `gradlew.bat --offline --no-daemon clean build`가 성공했다. JUnit/Spring 테스트 258개와 저장 코스 지도 Node.js 테스트 3개가 통과했다. Java 테스트 수는 정리된 기능의 전용 테스트 한 건이 빠지면서 줄었다. 위 MySQL 복원 결과는 기존 검증 기록이다.
