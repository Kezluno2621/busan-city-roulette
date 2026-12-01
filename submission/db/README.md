# MySQL DB 재현

[cityroulette-demo-public-data.sql](cityroulette-demo-public-data.sql)은 공개 관광 장소와 출처를 각각 395건 담은 데이터 파일입니다. MySQL 8과 Java 17로 새 DB를 만들어 실행합니다.

## 1. 새 데이터베이스 준비

MySQL 콘솔에 관리자 계정으로 접속해 이전 프로젝트와 이름이 겹치지 않는 빈 DB를 만듭니다.

```sql
CREATE DATABASE cityroulette_submission
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
```

로컬 DB에 로그인할 계정은 MySQL에서 준비합니다. Flyway를 처음 실행할 때 해당 DB의 테이블과 인덱스를 만들 권한이 필요합니다.

## 2. Flyway 초기 실행

프로젝트 루트에서 PowerShell을 열고 `java -version`으로 Java 17을 확인합니다. 다른 버전이 표시되면 `JAVA_HOME`과 `PATH`를 설치한 Java 17 위치로 설정합니다. DB 비밀번호는 아래 로컬 프롬프트에 입력합니다.

```powershell
$env:DB_HOST = '127.0.0.1'
$env:DB_PORT = '3306'
$env:DB_NAME = 'cityroulette_submission'
$env:DB_USERNAME = Read-Host 'MySQL 사용자명'
$securePassword = Read-Host 'MySQL 비밀번호' -AsSecureString
$env:DB_PASSWORD = [System.Net.NetworkCredential]::new('', $securePassword).Password
.\gradlew.bat bootRun '--args=--spring.profiles.active=default --spring.flyway.enabled=true --server.address=127.0.0.1 --server.port=18090'
```

콘솔에서 서버가 시작되면 Flyway 초기화가 끝난 상태입니다. `Ctrl+C`로 앱을 종료합니다.

## 3. 공개 데이터 가져오기

프로젝트 루트에서 `mysql.exe`가 PATH에 있으면 아래 명령을 실행합니다. PATH에 없다면 MySQL 설치 폴더의 `bin\mysql.exe`를 지정합니다.

```powershell
$dump = (Resolve-Path -LiteralPath '.\submission\db\cityroulette-demo-public-data.sql').Path.Replace('\', '/')
mysql.exe --host=$env:DB_HOST --port=$env:DB_PORT --user=$env:DB_USERNAME -p --database=$env:DB_NAME "--execute=SOURCE $dump"
```

데이터 가져오기는 새 DB에서 한 번 실행합니다. 2단계와 같은 명령으로 앱을 다시 시작한 뒤 [장소 목록](http://127.0.0.1:18090/places)을 엽니다. 코스 저장·즐겨찾기·파일 등록은 가입 후 이용할 수 있습니다.

## 복원 확인

| 항목 | 확인 결과 |
| --- | ---: |
| Flyway 적용 | V1~V12 |
| 장소 / 출처 / 원천 공급자 | 395 / 395 / 4 |
| 연결되지 않은 출처 / 같은 공급자 내 원천 ID 중복 | 0 / 0 |
| 회원 / 코스 / 즐겨찾기 / 여행기록 | 0 / 0 / 0 / 0 |
| 과거 마이그레이션이 생성하는 버스 테이블의 데이터 | 0 |

새 임시 MySQL 8.0.46에서 복원했고, Spring Boot 장소 API도 395건을 반환했습니다. 데이터 출처와 이미지 이용 조건은 `place_sources`에 보관됩니다.

SHA-256 `1585F103F8523CE2061E66A59EDC2542675EF014D061FF9A0E53D6CF9D6084A5`
