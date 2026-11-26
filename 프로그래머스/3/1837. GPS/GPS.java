import java.util.*;

class Solution {
    public int solution(int n, int m, int[][] edge_list, int k, int[] gps_log) {
        List<Integer>[] graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int[] edge : edge_list) {
            graph[edge[0]].add(edge[1]);
            graph[edge[1]].add(edge[0]);
        }

        
        //시점 T에서 N 노드로 올 수 있는 최소 수정수
        int[][] dp = new int[k][n + 1];

        for (int t = 0; t < k; t++) {
            Arrays.fill(dp[t], Integer.MAX_VALUE);
        }

        dp[0][gps_log[0]] = 0;

        for (int t = 1; t < k; t++) {
            for (int previous = 1; previous <= n; previous++) {
                if (dp[t - 1][previous] == Integer.MAX_VALUE) continue;

                // 같은 노드에 머무는 경우
                int cost = gps_log[t] == previous ? 0 : 1;
                // 현재랑 과거 시점의 해당 노드에 가중치가 더 낮은 걸로 변형
                dp[t][previous] = Math.min(
                    dp[t][previous],
                    dp[t - 1][previous] + cost
                );

                // 인접 노드로 이동하는 경우
                for (int next : graph[previous]) {
                    cost = gps_log[t] == next ? 0 : 1;
                    dp[t][next] = Math.min(
                        dp[t][next],
                        dp[t - 1][previous] + cost
                    );
                }
            }
        }

        int answer = dp[k - 1][gps_log[k - 1]];
        if(answer == Integer.MAX_VALUE) answer = -1;
        return answer;
    }
}