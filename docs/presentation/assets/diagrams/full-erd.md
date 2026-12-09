# City Roulette ERD

Flyway의 PK, FK, UNIQUE를 기준으로 핵심 관계를 표시했습니다. import_runs는 다른 테이블에 FK가 없는 실행 이력입니다.

```mermaid
erDiagram
    MEMBERS ||--o{ SAVED_COURSES : owns
    MEMBERS ||--o{ PLACE_FAVORITES : saves
    MEMBERS ||--o{ TRIP_RECORDS : writes
    PLACES ||--o{ PLACE_SOURCES : sourced_by
    PLACES ||--o{ PLACE_MERGE_CANDIDATES : subject
    PLACES ||--o{ PLACE_MERGE_CANDIDATES : compared_with
    PLACES ||--o{ PLACE_FAVORITES : bookmarked
    PLACES o|--o{ SAVED_COURSE_PLACES : referenced
    SAVED_COURSES ||--o{ SAVED_COURSE_PLACES : contains
    MEMBERS {
        BIGINT id PK
        VARCHAR username UK
        VARCHAR email UK
    }
    PLACES {
        BIGINT id PK
        VARCHAR source
        VARCHAR external_id
        VARCHAR name
        VARCHAR normalized_name
    }
    PLACE_SOURCES {
        BIGINT id PK
        BIGINT place_id FK
        VARCHAR provider
        VARCHAR external_id
    }
    PLACE_MERGE_CANDIDATES {
        BIGINT id PK
        BIGINT place_id FK
        BIGINT candidate_place_id FK
    }
    IMPORT_RUNS {
        BIGINT id PK
        VARCHAR provider
        VARCHAR status
    }
    SAVED_COURSES {
        BIGINT id PK
        BIGINT member_id FK
        BIGINT version
    }
    SAVED_COURSE_PLACES {
        BIGINT id PK
        BIGINT saved_course_id FK
        BIGINT place_id FK
        INT visit_order
    }
    PLACE_FAVORITES {
        BIGINT id PK
        BIGINT member_id FK
        BIGINT place_id FK
    }
    TRIP_RECORDS {
        BIGINT id PK
        BIGINT member_id FK
    }
```

| 테이블 | 제약과 동작 |
| --- | --- |
| `places` | `UNIQUE(source, external_id)`. V12에서 V2의 `UNIQUE(external_id)`를 제거합니다. |
| `place_sources` | `UNIQUE(provider, external_id)` |
| `place_merge_candidates` | `UNIQUE(place_id, candidate_place_id)` |
| `place_favorites` | `UNIQUE(member_id, place_id)` |
| `saved_course_places` | `UNIQUE(saved_course_id, visit_order)`, `UNIQUE(saved_course_id, place_id)`. 원본 장소 FK에 `ON DELETE SET NULL`, 코스 FK에 `ON DELETE CASCADE`를 적용합니다. |

## 이전 스키마 V8~V9

```mermaid
erDiagram
    BUS_ROUTES ||--o{ BUS_ROUTE_STOPS : has
    BUS_STOPS ||--o{ BUS_ROUTE_STOPS : visited_at
    BUS_ROUTES {
        BIGINT id PK
        VARCHAR external_route_id UK
    }
    BUS_STOPS {
        BIGINT id PK
        VARCHAR external_stop_id UK
    }
    BUS_ROUTE_STOPS {
        BIGINT id PK
        BIGINT bus_route_id FK
        BIGINT bus_stop_id FK
        INT stop_sequence
    }
```

`bus_route_stops`의 복합 유일성은 `(bus_route_id, stop_sequence)`입니다. 노선에서 같은 정류장이 여러 순번에 나타날 수 있습니다. 최신 추천·룰렛 경로는 이 스키마를 사용하지 않습니다.

[SQL 및 코드 근거](../../SOURCE_REFERENCE.md)
