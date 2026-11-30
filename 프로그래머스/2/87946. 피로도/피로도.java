import java.util.*;

class Solution {
    
    public int solution(int k, int[][] dungeons) {
        int n = dungeons.length;
        Arrays.sort(dungeons, (a, b) -> (b[0] - b[1]) - (a[0] - a[1]));

        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        dp[0] = k;

        //(최소 필요 피로도 − 소모 피로도)가 큰 순서
        for (int[] d : dungeons) {
            for (int j = n - 1; j >= 0; j--) {
                if (dp[j] >= d[0]) {
                    dp[j + 1] = Math.max(dp[j + 1], dp[j] - d[1]);
                }
            }
        }

        for (int j = n; j >= 0; j--)
            if (dp[j] >= 0) return j;
        return 0;
    }
}