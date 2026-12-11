# City Roulette 향후 개선 로드맵

기말 프로젝트에서는 부산 관광 장소 수집·검색, 맞춤 추천, 가중 룰렛, 직선거리 기반 방문 순서, 코스 저장과 독립 여행 기록을 구현했다. 아래 항목은 모두 후속 개발 범위다. 단계는 여행 중 활용도와 기능 간 의존성에 따라 정했으며, 일정과 마감일은 확정하지 않았다.

우선순위 P1은 여행 진행의 기반, P2는 이동 안내와 시각화, P3는 여행 이후 활용과 데이터 개선을 뜻한다.

## Phase 1. 여행 경험 연결

저장한 코스를 스마트폰에서 시작해 장소를 방문하고 기록을 남길 수 있도록 연결한다. [Travel Experience 마일스톤](https://github.com/Kezluno2621/busan-city-roulette/milestone/3)

| 우선순위 | 작업 | 확인할 결과 |
| --- | --- | --- |
| P1 | [#24 코스와 장소별 여행 기록 연결](https://github.com/Kezluno2621/busan-city-roulette/issues/24) | 방문 장소에 사진·메모·실제 방문 시간을 기록하고 코스 상세에서 확인한다. 기존 독립 여행 기록과 회원별 소유권 검증을 유지한다. |
| P1 | [#25 모바일 여행 진행 모드](https://github.com/Kezluno2621/busan-city-roulette/issues/25) | 현재·다음 장소와 진행률을 보여 준다. 방문 완료와 건너뛰기를 구별해 저장하며 다시 접속해도 이어서 진행한다. |

## Phase 2. 실제 이동 및 시각화

다음 목적지까지의 이동 안내를 보강하고 가중 추첨 과정을 화면에서 보여 준다. 외부 서비스 장애 중에도 직선거리 기반 추천과 코스 조회를 이용할 수 있게 한다. [Routing and Visualization 마일스톤](https://github.com/Kezluno2621/busan-city-roulette/milestone/4)

| 우선순위 | 작업 | 확인할 결과 |
| --- | --- | --- |
| P2 | [#26 실제 도로 경로 및 이동 거리](https://github.com/Kezluno2621/busan-city-roulette/issues/26) | 직선거리와 도로 경로를 구별하고, 확인 가능한 곳에는 구간별 예상 시간과 외부 길찾기 링크를 제공한다. |
| P2 | [#17 부산 버스 정류장 및 대중교통 안내](https://github.com/Kezluno2621/busan-city-roulette/issues/17) | 주변 정류장, 다음 목적지까지의 노선·환승 정보를 제공한다. [기존 데이터·API 조사 #14](https://github.com/Kezluno2621/busan-city-roulette/issues/14)를 선행한다. |
| P2 | [#27 가중 룰렛 및 핀볼 시뮬레이션](https://github.com/Kezluno2621/busan-city-roulette/issues/27) | 랜덤성에 따른 선택 확률의 변화를 보여 준다. 서버 확정 결과와 연출을 일치시키고 모바일 및 애니메이션 건너뛰기를 지원한다. |

## Phase 3. 서비스 고도화

완료한 여행을 돌아보고 선택한 코스를 공유할 수 있게 한다. 실제 여행 활동을 활용한 추천을 실험하고, 공공데이터 출처와 회원 기록을 보존하면서 중복 장소를 관리한다. [Service Enhancement 마일스톤](https://github.com/Kezluno2621/busan-city-roulette/milestone/5)

| 우선순위 | 작업 | 확인할 결과 |
| --- | --- | --- |
| P3 | [#28 코스별 후기 및 여행 결과 요약](https://github.com/Kezluno2621/busan-city-roulette/issues/28) | 완료한 코스의 전체 후기, 방문 기록 타임라인과 사진을 함께 보여 준다. |
| P3 | [#29 여행 기록 기반 개인화와 가중치 검증](https://github.com/Kezluno2621/busan-city-roulette/issues/29) | 방문 기록과 즐겨찾기를 반영한 추천을 기존 방식과 비교하고 결과를 문서화한다. |
| P3 | [#30 중복 장소 검증 및 실제 병합](https://github.com/Kezluno2621/busan-city-roulette/issues/30) | 검증된 장소만 대표 장소에 연결하고 원천 출처, 코스 스냅샷과 회원 참조를 보존한다. |
| P3 | [#31 여행 코스 공유](https://github.com/Kezluno2621/busan-city-roulette/issues/31) | 소유자가 선택한 코스를 링크로 공개하고 철회할 수 있게 한다. 개인 기록과 사진은 기본적으로 비공개로 유지한다. |

## 개발을 시작할 때

장소별 기록 연결(#24)을 먼저 완료하고 모바일 진행(#25)을 붙인다. 이 흐름에서 현재 위치와 다음 목적지를 어떻게 보여 줄지 정한 뒤 도로 경로와 대중교통 안내를 검증한다. 시뮬레이션(#27)은 경로 연동과 독립적으로 진행할 수 있다. 후기와 개인화는 방문 기록이 연결된 뒤 구현하고, 공개 링크에는 소유권 및 접근 범위 검증을 포함한다.

기말 버전의 범위와 발표 피드백은 [프로젝트 회고록](RETROSPECTIVE.md), 작업별 진행 상황은 [GitHub Issues](https://github.com/Kezluno2621/busan-city-roulette/issues)에서 확인할 수 있다.
