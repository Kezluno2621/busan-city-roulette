
package com.cityroulette.domain.course.service;

// 추천 알고리즘에서 사용하는 설정 정보를 가져오기 위한 클래스
import com.cityroulette.domain.recommendation.config.RecommendationSettings;

// 사용자가 선택한 카테고리 적용 방식(PREFERRED, REQUIRED, ONLY)
import com.cityroulette.domain.recommendation.dto.CategorySelectionMode;

// 장소 정보, 추천 점수, 추천 이유 등을 포함하는 추천 결과 DTO
import com.cityroulette.domain.recommendation.dto.RecommendationResultDto;

import java.util.ArrayList;       // 데이터를 추가하거나 제거할 수 있는 리스트
import java.util.Comparator;      // 객체 간 비교 기준을 설정하는 인터페이스
import java.util.LinkedHashMap;    // 데이터의 삽입 순서를 유지하는 Map
import java.util.LinkedHashSet;    // 데이터의 삽입 순서를 유지하는 Set
import java.util.List;            // 순서가 있는 데이터 목록
import java.util.Locale;          // 국가 및 언어 환경 설정
import java.util.Set;             // 중복을 허용하지 않는 자료구조
import java.util.SplittableRandom; // 시드를 기반으로 난수를 생성하는 클래스
import java.util.concurrent.ThreadLocalRandom; // 스레드별 난수 생성기

import org.springframework.stereotype.Component;

/**
 * 여행 코스에 포함할 방문 장소를 선택하는 클래스
 *
 * 주요 기능
 * 1. 유효하지 않은 좌표를 가진 장소 제거
 * 2. 동일한 장소 ID를 가진 중복 후보 제거
 * 3. 사용자가 요청한 카테고리 우선 선택
 * 4. 카테고리 다양성을 고려한 장소 선택
 * 5. 추천 점수 기반의 가중 랜덤 선택
 *
 * 추천 점수 자체를 계산하는 클래스는 아니다.
 * 이미 추천 점수가 계산된 장소 후보들을 전달받아
 * 실제 코스에 포함할 장소를 선택한다.
 *
 * 선택된 장소의 최종 방문 순서는
 * CourseOrderingService에서 결정한다.
 */
@Component // Spring이 해당 클래스를 Bean으로 등록하고 관리
public class CourseCandidateSelector {

    // 추천 알고리즘에 필요한 설정값을 관리하는 객체
    // 새로운 카테고리에 부여하는 추가 점수 등을 가져올 때 사용
    private final RecommendationSettings settings;

    /**
     * 생성자를 이용하여 RecommendationSettings 객체를 주입받는다.
     */
    public CourseCandidateSelector(RecommendationSettings settings) {
        this.settings = settings;
    }

    /**
     * 추천 후보 목록에서 실제 방문할 장소를 선택하는 메서드
     *
     * candidates          : 추천 점수가 계산된 장소 후보 목록
     * requestedCount      : 사용자가 요청한 장소 개수
     * randomness          : 랜덤성 설정값(0~100)
     * requestedSeed       : 난수 생성에 사용할 시드값
     * categoryMode        : 카테고리 적용 방식
     * requestedCategories : 사용자가 선택한 카테고리 목록
     *
     * 반환값 : 최종 선택된 추천 장소 목록
     */
    public List<RecommendationResultDto> select(
            List<RecommendationResultDto> candidates,
            int requestedCount,
            int randomness,
            Long requestedSeed,
            CategorySelectionMode categoryMode,
            List<String> requestedCategories) {

        // ==========================================
        // 1. 유효하지 않은 좌표 및 중복 장소 제거
        // ==========================================

        /*
         * Key   : 장소 ID(Long)
         * Value : 추천 결과 DTO
         *
         * Map은 동일한 Key를 중복해서 저장할 수 없다.
         *
         * LinkedHashMap을 사용하여 장소 ID의 중복을 제거하면서
         * 기존 후보 목록의 삽입 순서를 유지한다.
         */
        LinkedHashMap<Long, RecommendationResultDto> unique =
                new LinkedHashMap<>();

        candidates.stream()

                // 위도와 경도가 유효한 장소만 남긴다.
                // this::hasValidCoordinates는 현재 클래스의
                // hasValidCoordinates() 메서드를 참조하는 문법이다.
                .filter(this::hasValidCoordinates)

                // 장소 ID를 Key로 사용하여 Map에 추가한다.
                // 동일한 ID가 이미 존재하면 기존 객체를 유지한다.
                .forEach(candidate ->
                        unique.putIfAbsent(candidate.placeId(), candidate));

        /*
         * Map에 저장된 Value만 가져와 ArrayList로 변환한다.
         *
         * available에는 좌표 검증과 중복 제거를 통과한
         * 실제 선택 가능한 장소들이 저장된다.
         *
         * ArrayList를 사용하는 이유는 장소가 선택될 때마다
         * 해당 장소를 후보 목록에서 제거해야 하기 때문이다.
         */
        List<RecommendationResultDto> available =
                new ArrayList<>(unique.values());

        // ==========================================
        // 2. 실제 선택 가능한 장소 개수 결정
        // ==========================================

        /*
         * 요청한 장소 개수와 실제 후보 개수 중 작은 값을 선택한다.
         *
         * 예시:
         * 요청 장소 5개, 실제 후보 3개
         * Math.min(5, 3) = 3
         *
         * 후보가 부족하더라도 가능한 장소 개수만큼 선택한다.
         */
        int count = Math.min(requestedCount, available.size());

        // 선택할 장소가 없다면 빈 리스트를 반환하고 메서드를 종료한다.
        if (count == 0) return List.of();

        // ==========================================
        // 3. 선택 결과를 관리할 자료구조 생성
        // ==========================================

        // 최종적으로 선택된 장소 객체를 저장하는 리스트
        List<RecommendationResultDto> selected = new ArrayList<>();

        /*
         * 현재까지 선택된 장소의 역할 유형을 저장하는 Set
         *
         * 예시:
         * 카페 A, 카페 B, 관광지 A가 선택된 경우
         *
         * selectedRoles = [CAFE, SIGHTSEEING]
         *
         * Set은 중복을 허용하지 않으므로
         * 동일한 역할 유형은 한 번만 저장된다.
         */
        Set<PlaceRole> selectedRoles = new LinkedHashSet<>();

        // ==========================================
        // 4. 난수 생성기 초기화
        // ==========================================

        /*
         * Seed(시드)는 의사 난수 생성기의 초기 상태를 결정하는 값이다.
         *
         * 사용자가 시드를 전달하지 않았다면 새로운 시드를 생성한다.
         * 사용자가 시드를 전달했다면 해당 값을 그대로 사용한다.
         *
         * 동일한 시드와 동일한 입력 조건을 사용하면
         * 같은 난수 순서를 재현할 수 있다.
         */
        long seed = requestedSeed == null
                ? ThreadLocalRandom.current().nextLong()
                : requestedSeed;

        // 위에서 결정한 시드를 기반으로 난수 생성기를 생성한다.
        SplittableRandom random = new SplittableRandom(seed);

        // ==========================================
        // 5. 사용자 요청 카테고리 우선 선택
        // ==========================================

        /*
         * 카테고리 모드가 REQUIRED 또는 PREFERRED이고
         * 사용자가 요청한 카테고리 목록이 존재한다면,
         * 해당 카테고리의 장소를 먼저 선택한다.
         *
         * 이 과정에서는 각 요청 역할에 해당하는 후보 중
         * 추천 점수가 가장 높은 장소를 선택한다.
         *
         * ONLY 모드에서는 이 과정을 실행하지 않는다.
         */
        if ((categoryMode == CategorySelectionMode.REQUIRED
                || categoryMode == CategorySelectionMode.PREFERRED)
                && requestedCategories != null) {

            addRequestedCategories(
                    available,
                    selected,
                    selectedRoles,
                    requestedCategories,
                    count);
        }

        // ==========================================
        // 6. 남은 장소 반복 선택
        // ==========================================

        /*
         * 아직 선택한 장소 개수가 목표 개수보다 적고,
         * 남은 후보가 존재하는 동안 반복한다.
         *
         * selected.size() : 현재까지 선택한 장소 개수
         * count           : 최종적으로 선택할 장소 개수
         * available       : 아직 선택되지 않은 후보 목록
         */
        while (selected.size() < count && !available.isEmpty()) {

            /*
             * 아직 선택되지 않은 역할 유형의 장소들을 추출한다.
             *
             * 예를 들어 이미 카페가 선택된 경우,
             * 관광지, 음식점, 문화시설 등의 후보를
             * 우선적으로 고려하기 위한 과정이다.
             */
            List<RecommendationResultDto> diverse = available.stream()

                    // 역할이 OTHER(기타)인 장소는
                    // 새로운 역할을 우선 선택하는 후보에서 제외한다.
                    .filter(candidate -> role(candidate) != PlaceRole.OTHER)

                    // 이미 선택한 역할이 아닌 장소만 남긴다.
                    .filter(candidate ->
                            !selectedRoles.contains(role(candidate)))

                    // 필터링한 결과를 List로 반환한다.
                    .toList();

            /*
             * 이번 반복에서 실제 선택 대상으로 사용할 후보 목록
             *
             * 다음 두 조건 중 하나라도 만족하면 available을 사용한다.
             *
             * 1. 카테고리 모드가 ONLY인 경우
             * 2. 새로운 역할의 후보가 존재하지 않는 경우
             *
             * 그 외에는 diverse를 사용하여
             * 아직 선택하지 않은 카테고리를 우선 고려한다.
             *
             * ONLY 모드는 전체 DB에서 모든 카테고리를 허용한다는
             * 의미가 아니라 전달받은 후보 목록을 그대로 사용한다는 의미다.
             */
            List<RecommendationResultDto> choicePool =
                    categoryMode == CategorySelectionMode.ONLY
                    || diverse.isEmpty()
                    ? available
                    : diverse;

            /*
             * 사용자가 설정한 랜덤성에 따라 선택 방식을 결정한다.
             *
             * randomness == 0
             * -> 추천 점수와 다양성 등을 기준으로 결정적 선택
             *
             * randomness > 0
             * -> 추천 점수 기반의 가중 랜덤 선택
             *
             * count - selected.size()
             * -> 앞으로 추가로 선택해야 하는 장소 개수
             */
            RecommendationResultDto chosen = randomness == 0
                    ? deterministicChoice(choicePool, selectedRoles)
                    : randomChoice(
                            choicePool,
                            selectedRoles,
                            count - selected.size(),
                            randomness,
                            random);

            // 선택된 장소를 최종 결과 목록에 추가한다.
            selected.add(chosen);

            // 선택된 장소의 역할 유형을 Set에 기록한다.
            selectedRoles.add(role(chosen));

            /*
             * 선택된 장소를 남은 후보 목록에서 제거한다.
             *
             * 다음 반복에서 동일한 장소가 다시 선택되지 않도록 한다.
             * 이러한 방식을 비복원 추출이라고 한다.
             */
            available.remove(chosen);
        }

        // 최종적으로 선택된 여행 장소 목록 반환
        return selected;
    }

    /**
     * 사용자가 요청한 카테고리의 장소를 우선적으로 선택하는 메서드
     *
     * available           : 남아 있는 추천 후보 목록
     * selected            : 현재까지 선택된 장소 목록
     * selectedRoles       : 현재까지 선택된 역할 유형
     * requestedCategories : 사용자가 요청한 카테고리
     * count               : 최종 선택할 장소 개수
     */
    private void addRequestedCategories(
            List<RecommendationResultDto> available,
            List<RecommendationResultDto> selected,
            Set<PlaceRole> selectedRoles,
            List<String> requestedCategories,
            int count) {

        // 사용자가 요청한 카테고리를 순서대로 확인한다.
        for (String requestedCategory : requestedCategories) {

            // 필요한 장소 개수를 모두 선택했다면 반복문을 종료한다.
            if (selected.size() >= count) break;

            /*
             * 문자열 형태의 카테고리를 내부 역할 유형으로 변환한다.
             *
             * 예시:
             * "RESTAURANT" -> MEAL
             * "CAFE"       -> CAFE
             */
            PlaceRole requiredRole = role(requestedCategory);

            /*
             * 현재 요청한 역할에 해당하는 장소 중
             * 추천 점수가 가장 높은 장소를 선택한다.
             */
            RecommendationResultDto required = available.stream()

                    // 요청한 역할과 동일한 후보만 남긴다.
                    .filter(candidate -> role(candidate) == requiredRole)

                    /*
                     * Comparator를 사용하여 객체의 비교 기준을 설정한다.
                     *
                     * 첫 번째 비교 기준: 추천 점수
                     * 두 번째 비교 기준: 장소 ID
                     *
                     * max()는 비교 기준상 가장 큰 객체를 선택한다.
                     *
                     * 장소 ID에 음수를 붙이는 이유:
                     * 점수가 같을 경우 더 작은 장소 ID를 선택하기 위함이다.
                     *
                     * 예시:
                     * ID 100 -> -100
                     * ID 200 -> -200
                     *
                     * -100이 더 크므로 ID 100인 장소가 선택된다.
                     */
                    .max(Comparator
                            .comparingDouble(RecommendationResultDto::score)
                            .thenComparing(item -> -item.placeId()))

                    // 조건에 해당하는 후보가 없다면 null을 반환한다.
                    .orElse(null);

            // 요청한 역할의 후보가 존재하는 경우에만 선택한다.
            if (required != null) {

                // 최종 선택 목록에 장소를 추가한다.
                selected.add(required);

                // 해당 역할이 선택되었다는 정보를 기록한다.
                selectedRoles.add(requiredRole);

                // 동일한 장소가 다시 선택되지 않도록 후보에서 제거한다.
                available.remove(required);
            }
        }
    }

    /**
     * 랜덤성이 "0"일 때 사용하는 결정적 장소 선택 메서드
     *
     * 후보를 무작위로 선택하지 않고 정해진 비교 기준에 따라 선택한다.
     *
     * 비교 우선순위
     * 1. 추천 점수 + 새로운 역할에 대한 추가 점수
     * 2. 더 가까운 장소
     * 3. 더 작은 장소 ID
     */
    private RecommendationResultDto deterministicChoice(
            List<RecommendationResultDto> candidates,
            Set<PlaceRole> selectedRoles) {

        return candidates.stream().max(Comparator

                /*
                 * 첫 번째 비교 기준
                 *
                 * 추천 점수에 카테고리 다양성 보너스를 더한다.
                 *
                 * 이미 선택된 역할이면 추가 점수는 0이다.
                 *
                 * 새로운 역할이면 RecommendationSettings에
                 * 설정된 categoryNoveltyBonus 값을 추가한다.
                 */
                .comparingDouble((RecommendationResultDto item) ->
                        item.score()
                        + (selectedRoles.contains(role(item))
                                ? 0
                                : settings.course().categoryNoveltyBonus()))

                /*
                 * 두 번째 비교 기준
                 *
                 * 첫 번째 비교 점수가 같으면 거리가 가까운 장소를 선택한다.
                 *
                 * max()를 사용하기 때문에 거리에 음수를 붙인다.
                 *
                 * 거리 500m  -> -500
                 * 거리 1000m -> -1000
                 *
                 * -500이 더 크므로 가까운 장소가 선택된다.
                 */
                .thenComparingDouble(item -> -item.distanceMeters())

                /*
                 * 세 번째 비교 기준
                 *
                 * 비교 점수와 거리까지 같으면
                 * 더 작은 장소 ID를 가진 장소를 선택한다.
                 */
                .thenComparing(item -> -item.placeId()))

                // 선택할 후보가 존재하지 않으면 예외를 발생시킨다.
                .orElseThrow();
    }

    /**
     * 추천 점수 기반의 가중 랜덤 선택 메서드
     *
     * 모든 장소를 동일한 확률로 선택하지 않고,
     * 추천 점수와 카테고리 다양성에 따라 선택 가중치를 계산한다.
     *
     * candidates    : 이번 선택에서 사용할 후보 목록
     * selectedRoles : 이미 선택된 역할 유형
     * remaining     : 앞으로 선택해야 하는 장소 개수
     * randomness    : 랜덤성 설정값(0~100)
     * random        : 난수 생성기
     */
    private RecommendationResultDto randomChoice(
            List<RecommendationResultDto> candidates,
            Set<PlaceRole> selectedRoles,
            int remaining,
            int randomness,
            SplittableRandom random) {

        // ==========================================
        // 1. 랜덤 선택에 사용할 후보 범위 결정
        // ==========================================

        /*
         * 랜덤성이 높아질수록 더 많은 후보를 선택 대상으로 고려한다.
         *
         * N : 현재 후보 개수
         * K : 앞으로 선택해야 하는 장소 개수
         * R : 랜덤성
         *
         * 계산식:
         * poolSize = min(N, K + ceil((N - K) * R / 100))
         *
         * 예시:
         * 전체 후보 10개, 남은 선택 개수 3개, 랜덤성 50
         *
         * 3 + ceil((10 - 3) * 50 / 100)
         * = 3 + ceil(3.5)
         * = 7
         *
         * 따라서 입력 후보 목록의 앞부분 7개를 사용한다.
         *
         * Math.ceil() : 소수점 이하를 올림
         * Math.min()  : 후보 개수를 초과하지 않도록 제한
         */
        int poolSize = Math.min(
                candidates.size(),
                remaining + (int) Math.ceil(
                        (candidates.size() - remaining)
                        * randomness / 100.0));

        /*
         * 후보 목록에서 인덱스 0부터 poolSize 직전까지 가져온다.
         *
         * subList(0, 3) -> 인덱스 0, 1, 2
         *
         * 이 메서드는 후보를 추천 점수순으로 다시 정렬하지 않는다.
         * 따라서 어떤 장소들이 포함되는지는 입력 목록의 순서에 의존한다.
         */
        List<RecommendationResultDto> pool =
                candidates.subList(0, poolSize);

        // ==========================================
        // 2. 추천 점수가 미치는 영향력 결정
        // ==========================================

        /*
         * exponent는 가중치 계산에 사용할 지수값이다.
         *
         * 랜덤성이 높을수록 exponent가 작아진다.
         *
         * 랜덤성 0   -> 4.0
         * 랜덤성 50  -> 2.35
         * 랜덤성 100 -> 0.7
         *
         * 지수가 크면 추천 점수에 따른 가중치 차이가 커지고,
         * 지수가 작으면 후보들 사이의 가중치 차이가 줄어든다.
         *
         * 단, 실제로 랜덤성이 0이면 이 메서드를 호출하지 않고
         * deterministicChoice()를 호출한다.
         *
         * 랜덤성이 100이어도 지수가 0.7이기 때문에
         * 모든 장소의 선택 확률이 동일해지지는 않는다.
         */
        double exponent = 4.0 - 3.3 * randomness / 100.0;

        // ==========================================
        // 3. 전체 후보의 가중치 합 계산
        // ==========================================

        /*
         * 각 후보의 randomWeight() 계산 결과를 모두 더한다.
         *
         * 예시:
         * 장소 A의 가중치 = 50
         * 장소 B의 가중치 = 30
         * 장소 C의 가중치 = 20
         *
         * total = 100
         *
         * 각 장소의 선택 확률은 다음과 같이 계산할 수 있다.
         *
         * 장소의 선택 확률 = 해당 장소의 가중치 / 전체 가중치 합
         *
         * 따라서 A는 50%, B는 30%, C는 20%의 확률을 갖는다.
         */
        double total = pool.stream()

                // 각 장소 객체를 double 자료형의 가중치로 변환한다.
                .mapToDouble(item ->
                        randomWeight(item, selectedRoles, exponent))

                // 변환된 가중치를 모두 더한다.
                .sum();

        // ==========================================
        // 4. 전체 가중치 범위에서 난수 생성
        // ==========================================

        /*
         * 0 이상 total 미만의 실수 난수를 생성한다.
         *
         * 예를 들어 total이 100이라면
         * 0 이상 100 미만의 난수가 생성된다.
         */
        double pick = random.nextDouble(total);

        /*
         * 반복문에서 결과를 반환하지 못한 경우 사용할 기본 후보
         *
         * 후보 목록의 마지막 장소를 지정한다.
         * 부동소수점 연산 오차 등의 예외적인 상황에 대비한다.
         */
        RecommendationResultDto chosen = pool.get(pool.size() - 1);

        // ==========================================
        // 5. 가중치 구간을 이용하여 장소 선택
        // ==========================================

        /*
         * 전체 가중치를 하나의 연속된 구간이라고 생각한다.
         *
         * A : 가중치 50
         * B : 가중치 30
         * C : 가중치 20
         *
         * 0 -------- 50 ----- 80 ---- 100
         *      A         B        C
         *
         * 생성된 난수가 어느 가중치 구간에 속하는지 확인한다.
         *
         * 예를 들어 pick = 65인 경우:
         *
         * A 검사: 65 - 50 = 15
         *         아직 양수이므로 다음 장소 검사
         *
         * B 검사: 15 - 30 = -15
         *         0 이하가 되었으므로 B 선택
         *
         * 이러한 방식을 가중 랜덤 선택 또는
         * 룰렛 휠 선택(Roulette Wheel Selection)이라고 한다.
         */
        for (RecommendationResultDto item : pool) {

            // 현재 난수에서 해당 장소의 가중치를 차감한다.
            pick -= randomWeight(item, selectedRoles, exponent);

            // 값이 0 이하가 되는 순간 해당 장소를 선택한다.
            if (pick <= 0) return item;
        }

        // 반복문에서 장소를 반환하지 못했다면 마지막 후보를 반환한다.
        return chosen;
    }

    /**
     * 개별 장소의 랜덤 선택 가중치를 계산하는 메서드
     *
     * item          : 가중치를 계산할 추천 장소
     * selectedRoles : 현재까지 선택된 역할 유형
     * exponent      : 랜덤성에 따라 계산된 지수
     *
     * 반환값 : 해당 장소의 선택 가중치
     */
    private double randomWeight(
            RecommendationResultDto item,
            Set<PlaceRole> selectedRoles,
            double exponent) {

        /*
         * 카테고리 다양성에 따른 가중치 계수
         *
         * 이미 선택된 역할이면 1.0
         * 아직 선택되지 않은 역할이면 1.35
         *
         * 새로운 역할에 기존 가중치의 35%를 추가한다.
         *
         * 주의:
         * 선택 확률이 35%p 증가한다는 의미가 아니라
         * 해당 장소의 가중치가 1.35배가 된다는 의미다.
         */
        double diversity =
                selectedRoles.contains(role(item)) ? 1.0 : 1.35;

        /*
         * 최종 가중치 계산식
         *
         * 가중치 = max(1, 추천 점수 + 1)^exponent * diversity
         *
         * Math.max(1, item.score() + 1)
         * -> 제곱 계산에 사용할 밑을 최소 1 이상으로 유지
         *
         * Math.pow(a, b)
         * -> a의 b제곱 계산
         *
         * 추천 점수가 높은 장소는 더 큰 가중치를 갖는다.
         * 새로운 역할의 장소는 추가 가중치를 부여받는다.
         */
        return Math.pow(
                Math.max(1, item.score() + 1),
                exponent) * diversity;
    }

    /**
     * 추천 후보에 존재하지 않는 주요 장소 유형을 확인하는 메서드
     *
     * 후보 목록에 관광지, 카페, 음식점, 문화시설이
     * 각각 존재하는지 검사한다.
     *
     * 반환값 : 존재하지 않는 장소 유형의 이름 목록
     *
     * 이 메서드는 부족한 장소를 새로 수집하거나 선택하지 않는다.
     */
    public List<String> missingDiversityTypes(
            List<RecommendationResultDto> candidates) {

        // 후보 목록에 존재하는 역할 유형을 저장할 Set
        Set<PlaceRole> roles = new LinkedHashSet<>();

        /*
         * 각 장소의 카테고리를 역할 유형으로 변환한 후 Set에 추가한다.
         *
         * 동일한 역할이 여러 번 등장해도 한 번만 저장된다.
         */
        candidates.forEach(candidate ->
                roles.add(role(candidate)));

        // 후보 목록에 존재하지 않는 장소 유형을 저장할 리스트
        List<String> missing = new ArrayList<>();

        // 관광지가 존재하지 않는 경우
        if (!roles.contains(PlaceRole.SIGHTSEEING))
            missing.add("관광지");

        // 카페가 존재하지 않는 경우
        if (!roles.contains(PlaceRole.CAFE))
            missing.add("카페");

        // 음식점이 존재하지 않는 경우
        if (!roles.contains(PlaceRole.MEAL))
            missing.add("음식점");

        // 문화시설이 존재하지 않는 경우
        if (!roles.contains(PlaceRole.CULTURE))
            missing.add("문화시설");

        /*
         * 부족한 장소 유형 목록 반환
         *
         * CourseGenerationService에서 이 결과를 이용하여
         * 사용자에게 제공할 데이터 제약사항을 구성한다.
         *
         * 현재 WALKING과 OTHER는 부족 여부를 검사하지 않는다.
         */
        return missing;
    }

    /**
     * 추천 결과 DTO에서 카테고리를 가져와 역할 유형으로 변환한다.
     *
     * item : 추천 장소 정보를 담고 있는 DTO
     */
    public PlaceRole role(RecommendationResultDto item) {

        // DTO에서 category 값을 추출한 후
        // 문자열을 매개변수로 받는 role() 메서드를 호출한다.
        return role(item.category());
    }

    /**
     * 문자열 형태의 카테고리를 내부 역할 유형으로 변환한다.
     *
     * 공공데이터마다 카테고리를 표현하는 방식이 다를 수 있으므로
     * 키워드를 기준으로 통일된 역할 유형으로 분류한다.
     *
     * 예시:
     * "음식점", "RESTAURANT", "식사" -> MEAL
     * "카페", "디저트", "CAFE"      -> CAFE
     *
     * 키워드 기반의 규칙 분류 방식이다.
     */
    public PlaceRole role(String category) {

        /*
         * 카테고리 문자열을 정규화한다.
         *
         * category가 null이면 빈 문자열을 사용한다.
         *
         * trim()
         * -> 문자열 앞뒤의 공백 제거
         *
         * toLowerCase(Locale.ROOT)
         * -> 특정 국가의 언어 환경에 의존하지 않고 소문자로 변환
         *
         * 예시:
         * "  RESTAURANT  " -> "restaurant"
         */
        String key = category == null
                ? ""
                : category.trim().toLowerCase(Locale.ROOT);

        /*
         * 음식점 역할 분류
         *
         * contains()는 문자열에 특정 단어가 포함되어 있는지 확인한다.
         * equals()는 문자열 전체가 일치하는지 확인한다.
         */
        if (key.contains("음식")
                || key.contains("식사")
                || key.contains("restaurant")
                || key.equals("food")) {

            return PlaceRole.MEAL;
        }

        // 카페 및 디저트 관련 장소 분류
        if (key.contains("카페")
                || key.contains("디저트")
                || key.contains("cafe")) {

            return PlaceRole.CAFE;
        }

        // 박물관, 전시 등의 문화시설 분류
        if (key.contains("문화")
                || key.contains("박물관")
                || key.contains("전시")
                || key.contains("culture")) {

            return PlaceRole.CULTURE;
        }

        // 공원, 산책로, 갈맷길 등의 산책 장소 분류
        if (key.contains("공원")
                || key.contains("산책")
                || key.contains("갈맷길")
                || key.contains("walking")) {

            return PlaceRole.WALKING;
        }

        // 관광지 및 명소 분류
        if (key.contains("관광")
                || key.contains("명소")
                || key.contains("attraction")) {

            return PlaceRole.SIGHTSEEING;
        }

        /*
         * 위 조건에 해당하지 않는 장소는 기타 유형으로 분류한다.
         *
         * 여러 조건을 동시에 만족하는 문자열은
         * 가장 먼저 일치한 조건의 역할로 분류된다.
         */
        return PlaceRole.OTHER;
    }

    /**
     * 추천 장소의 위도와 경도가 유효한지 확인하는 메서드
     *
     * item : 좌표를 검사할 추천 장소 DTO
     *
     * 반환값
     * true  : 유효한 좌표
     * false : 유효하지 않은 좌표
     */
    private boolean hasValidCoordinates(RecommendationResultDto item) {

        /*
         * 좌표가 존재하는지 먼저 확인한다.
         *
         * && 연산자는 앞의 조건이 false이면
         * 뒤의 조건을 실행하지 않는 단축 평가를 지원한다.
         *
         * 따라서 좌표가 null인 경우 뒤의 숫자 검사 과정에서
         * NullPointerException이 발생하는 것을 방지할 수 있다.
         */
        return item.latitude() != null
                && item.longitude() != null

                // NaN(숫자가 아님), 양의 무한대, 음의 무한대 제외
                && Double.isFinite(item.latitude())
                && Double.isFinite(item.longitude())

                // 위도의 유효 범위: -90도 ~ 90도
                && item.latitude() >= -90
                && item.latitude() <= 90

                // 경도의 유효 범위: -180도 ~ 180도
                && item.longitude() >= -180
                && item.longitude() <= 180;

        // 좌표의 형식과 범위를 검증하는 것이며,
        // 실제로 부산에 위치하는 장소인지까지 검사하지는 않는다.
    }

    /**
     * 여행 장소의 역할 유형을 정의한 열거형
     *
     * 공공데이터에서 제공하는 여러 카테고리를
     * 일관된 기준으로 관리하기 위해 사용한다.
     */
    public enum PlaceRole {
        MEAL,        // 음식점
        CAFE,        // 카페
        SIGHTSEEING, // 관광지
        CULTURE,     // 문화시설
        WALKING,     // 산책 장소
        OTHER        // 기타 장소
    }
}
