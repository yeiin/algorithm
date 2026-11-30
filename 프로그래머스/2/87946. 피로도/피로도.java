import java.util.*;

class Solution {
    
    int answer = -1;
    
    int[][] dungeons;
    boolean[] visited;
    
    public void dfs(int k, int depth){
        
        boolean check = false;
        
        for(int i=0; i<visited.length; i++){
            if(!visited[i] && k>=dungeons[i][0]){
                visited[i] = true;
                check = true;
                dfs(k-dungeons[i][1], depth+1);
                visited[i] = false;
            }
        }
        
        if(!check){
            answer = Math.max(answer, depth);
            return;
        }
        
    }
    
    public int solution(int k, int[][] dungeons) {
        
        this.dungeons = dungeons;
        this.visited = new boolean[dungeons.length];
        
        dfs(k, 0);
        
        return answer;
    }
}