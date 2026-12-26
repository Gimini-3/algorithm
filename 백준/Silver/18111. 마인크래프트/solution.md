# 내 풀이 정리
1. 먼저 배열에 원소를 넣으며 제일 낮은 층과 제일 높은 층을 저장한다.
2. 제일 낮은 층부터 제일 높은 층까지 돌며 base층에서부터 브루트포스로 모든 층에서의 시간을 계산한다.
3. 이 때 주의할 점이 한 base층에서 다른층과의 모든 계산을 완료했을 때 인벤토리의 남은 블록 개수가 음수가 되면 안 된다.
4. 블록 개수가 음수가 아니라면 시간이 최소인지 계산하고 만약 시간이 같다면 높이가 큰 층을 선택한다.


# ai 피드백

## 1. 잘한 점

- **알고리즘 선택:** 높이의 범위가 0~256으로 제한되어 있으므로 완전탐색이 적절하다.
- **탐색 범위 최적화:** 실제 최소 높이부터 최대 높이까지만 탐색하여 불필요한 연산을 줄였다.
- **인벤토리 검증:** 탐색 도중이 아닌 모든 블록의 계산이 끝난 후 인벤토리를 검증한 것이 적절하다.
- **동점 처리:** 최소 시간이 같으면 더 높은 높이를 선택하도록 정확하게 구현했다.
- **자료형 선택:** 최대 소요 시간이 128,000,000이므로 int를 사용해도 안전하다.

## 2. 개선할 점

### 2-1. 정답 갱신 조건 단순화

**기존 코드**

```java
if (sum < min_time) {
    min_time = sum;
    max_height = base;
} else if (sum == min_time) {
    if (base > max_height) {
        min_time = sum;
        max_height = base;
    }
}
```

**개선 코드**

```java
if (sum <= min_time) {
    min_time = sum;
    max_height = base;
}
```

높이를 오름차순으로 탐색하므로 시간이 같다면 현재 높이가 이전에 저장된 높이보다 항상 높다.

따라서 별도의 높이 비교 없이 `<=` 조건만으로 처리할 수 있다.

### 2-2. 중복 연산 제거

**기존 코드**

```java
if (arr[i][j] >= base) {
    sum += (arr[i][j] - base) * 2;
    tem_b += (arr[i][j] - base);
} else {
    sum += (base - arr[i][j]);
    tem_b -= (base - arr[i][j]);
}
```

**개선 코드**

```java
int diff = arr[i][j] - base;

if (diff > 0) {
    sum += diff * 2;
} else {
    sum -= diff;
}

tem_b += diff;
```

높이 차이를 변수로 추출하고 부호를 활용하면 중복 연산과 인벤토리 계산을 줄일 수 있다.

### 2-3. 변수명 개선

Java의 camelCase 컨벤션을 준수하고 변수의 목적이 명확하게 드러나도록 작성한다.

| 기존 변수명 | 개선 변수명 |
|---|---|
| arr | land |
| sum | time |
| tem_b | inventory |
| base | targetHeight |
| min_time | minTime |
| max_height | bestHeight |
| min | minHeight |
| max | maxHeight |

### 2-4. 빈도 배열을 활용한 성능 최적화

이 문제에서는 땅의 위치나 순서가 중요하지 않고, 각 높이의 땅이 몇 개 존재하는지만 중요하다.

따라서 2차원 배열 대신 높이별 빈도 배열을 사용하면 연산 횟수를 크게 줄일 수 있다.

```text
기존 2차원 배열

┌───┬───┬───┐
│ 3 │ 2 │ 1 │
├───┼───┼───┤
│ 3 │ 2 │ 2 │
└───┴───┴───┘
       │
       │ 높이별 빈도 집계
       ▼
     0   1   2   3   4
   ┌───┬───┬───┬───┬───┐
   │ 0 │ 1 │ 3 │ 2 │ 0 │
   └───┴───┴───┴───┴───┘

count[1] = 1
count[2] = 3
count[3] = 2
```

**높이별 빈도 저장**

```java
int[] count = new int[257];

for (int i = 0; i < n; i++) {
    st = new StringTokenizer(br.readLine());

    for (int j = 0; j < m; j++) {
        int height = Integer.parseInt(st.nextToken());

        count[height]++;

        min = Math.min(min, height);
        max = Math.max(max, height);
    }
}
```

**목표 높이별 시간 계산**

```java
for (int target = min; target <= max; target++) {
    int remove = 0;
    int place = 0;

    for (int h = min; h <= max; h++) {
        if (h > target) {
            remove += (h - target) * count[h];
        } else {
            place += (target - h) * count[h];
        }
    }

    if (b + remove < place) continue;

    int time = remove * 2 + place;

    if (time <= minTime) {
        minTime = time;
        bestHeight = target;
    }
}
```

동일한 높이의 땅을 개별적으로 계산하지 않고 빈도만큼 곱하여 한 번에 계산한다.

### 2-5. 불필요한 import 제거

```java
import java.lang.*;
```

java.lang 패키지는 Java에서 자동으로 import하므로 명시적으로 선언할 필요가 없다.

## 3. 시간복잡도 및 공간복잡도 비교

H는 탐색할 높이 범위의 크기이다.

| 항목 | 기존 풀이 | 개선 풀이 |
|---|---|---|
| 알고리즘 | 완전탐색 | 완전탐색 + 빈도 배열 |
| 시간복잡도 | O(N × M × H) | O(N × M + H²) |
| 공간복잡도 | O(N × M) | O(1), 고정 크기 배열 |
| 최대 반복 횟수(입력 포함) | 64,500,000 | 316,049 |
| 최대 배열 원소 수 | 250,000 | 257 |

빈도 배열을 활용하면 최대 반복 횟수를 기준으로 약 204배의 연산량 감소 효과를 얻을 수 있다.

단, 실제 실행 시간이 204배 빨라진다는 의미는 아니다.

## 4. 핵심 복습 포인트

- 입력 데이터의 위치와 순서가 중요하지 않다면 빈도 배열을 고려한다.
- 데이터 개수가 많더라도 값의 범위가 작다면 동일한 값을 묶어서 계산한다.
- 오름차순과 내림차순 탐색 순서를 활용하여 동점 처리 조건을 단순화한다.
- 반복문 내부의 중복 연산은 변수로 추출한다.
- 문제의 입력 제한을 기준으로 시간복잡도와 정수 오버플로 가능성을 판단한다.

## 5. 총평

기존 코드는 논리적인 오류가 없으며 완전탐색의 범위 설정, 인벤토리 검증, 동점 처리를 적절하게 구현했다. 단, 실제 제출 및 채점은 수행하지 않았다.

이번 문제에서 가장 중요하게 복습해야 할 부분은 **데이터의 위치 정보가 필요하지 않고 값의 범위가 제한되어 있을 때, 빈도 배열을 활용하여 시간복잡도와 공간복잡도를 동시에 개선하는 방법**이다.
