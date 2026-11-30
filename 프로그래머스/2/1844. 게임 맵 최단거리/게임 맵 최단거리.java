import java.util.*;

class Solution {
    public int solution(int[][] maps) {
        int answer = -1;
        
        int n = maps.length;
        int m = maps[0].length;
        boolean[][] visited = new boolean[n][m];
        
        int[] dx = {-1, 1, 0, 0};
        int[] dy = {0, 0, -1, 1};
        
        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0,0,1});
        visited[0][0]=true;
        
        while(!q.isEmpty()){
            int[] curr = q.poll();
            
            if(curr[0]==n-1 && curr[1]==m-1){
                answer = curr[2];
                break;
            }
            
            for(int i=0; i<dx.length; i++){
                int nextX = curr[0] + dx[i];
                int nextY = curr[1] + dy[i];
                
                if(nextX<0 || nextX>=n || nextY<0 || nextY>=m ) continue;
                if(maps[nextX][nextY] == 0 || visited[nextX][nextY]) continue;
                
                q.add(new int[]{nextX, nextY, curr[2]+1});
                visited[nextX][nextY]=true;
            }
            
        }
        
        return answer;
    }
}