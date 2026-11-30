import java.util.*;

class Solution {
    public int solution(int m, int n, String[] board) {
        int answer = 0;
        
        char[][] boards = new char[m][n];
        
        for(int s=0; s<board.length; s++){
            boards[s] = board[s].toCharArray();
        }
        
        while(true){
            
            //사라질 블럭 체크
            boolean[][] check = new boolean[m][n];
            boolean isNext = false;
            
            for(int i=0; i<m-1; i++){
                for(int j=0; j<n-1; j++){
                    if(boards[i][j]=='*') continue;
                    
                    char group = boards[i][j];
                    if(boards[i][j]==group && boards[i][j+1]==group 
                        && boards[i+1][j]==group && boards[i+1][j+1]==group){
                        isNext = true;

                        check[i][j]=true;
                        check[i][j+1]=true;
                        check[i+1][j]=true;
                        check[i+1][j+1]=true;
                    }
                }
            }
            
            if(!isNext) break;
            
            //블럭 null 처리
            for(int i=0; i<m; i++){
                for(int j=0; j<n; j++){
                    if(check[i][j]){
                        answer++;
                        boards[i][j]='*';
                    } 
                }
            }
            
            Queue<Character> q = new ArrayDeque();
            
            //0열부터
            for(int j=0; j<n; j++){
                q.clear();
                for(int i=0; i<m; i++){
                    if(boards[i][j]!='*'){
                        q.add(boards[i][j]);
                    }
                }
                
                for(int i=0; i<m-q.size(); i++){
                    boards[i][j] = '*';
                }
                
                for(int i=m-q.size(); i<m; i++){
                    boards[i][j] = q.poll();
                }           
            }
        }
        
        return answer;
    }
}