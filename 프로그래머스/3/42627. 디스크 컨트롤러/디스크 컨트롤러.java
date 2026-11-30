import java.util.*;

class Solution {
    public int solution(int[][] jobs) {
        int n = jobs.length;

        // int[]{작업 번호, 소요 시간, 요청 시각}
        // 아직 요청 안 된 작업: 요청 시각 순
        PriorityQueue<int[]> waiting = new PriorityQueue<>((a, b) -> {
            if (a[2] != b[2]) return a[2] - b[2];
            return a[0] - b[0];
        });

        // 요청된 작업: 소요 시간 → 요청 시각 → 번호
        PriorityQueue<int[]> ready = new PriorityQueue<>((a, b) -> {
            if (a[1] != b[1]) return a[1] - b[1];
            if (a[2] != b[2]) return a[2] - b[2];
            return a[0] - b[0];
        });

        for (int i = 0; i < n; i++) {
            waiting.add(new int[]{i, jobs[i][1], jobs[i][0]});
        }

        int time = 0;
        int answer = 0;

        while (!waiting.isEmpty() || !ready.isEmpty()) {
            // 현재 시각까지 요청된 작업을 전부 ready로 옮김
            while (!waiting.isEmpty() && waiting.peek()[2] <= time) {
                ready.add(waiting.poll());
            }

            // 대기 중인 작업이 없으면 다음 요청 시각으로 점프 (디스크 쉬는 구간)
            if (ready.isEmpty()) {
                time = waiting.peek()[2];
                continue;
            }

            int[] curr = ready.poll();
            time += curr[1];
            answer += time - curr[2];
        }

        return answer / n;
    }
}