# 발표용 데이터 흐름

## 04·06 수집과 웹 요청

```mermaid
flowchart LR
  subgraph I[공공데이터 수집]
    A[TourAPI 및 부산시 API] --> C[RestClient와 JSON DTO]
    C --> P[Provider 및 Mapper]
    P --> N[NormalizedPlace]
    N --> S[PlaceImportService]
  end
  subgraph W[웹 요청]
    B[브라우저] --> CT[Spring MVC Controller]
    CT --> SV[추천 및 코스 Service]
    SV --> RP[JPA Repository]
  end
  S --> DB[(MySQL)]
  RP --> DB
```

## 11·13 코스 생성과 저장

```mermaid
flowchart LR
  A[출발지와 조건] --> B[장소 후보 점수]
  B --> C[가중 추첨 또는 결정적 선택]
  C --> D[순서 비교]
  D --> E[지도 좌표, 방문 순서, 저장 토큰]
  E --> F[로그인 후 토큰으로 저장]
  F --> G[코스 및 방문 장소 스냅샷]
```

[코드 근거](../../SOURCE_REFERENCE.md)
