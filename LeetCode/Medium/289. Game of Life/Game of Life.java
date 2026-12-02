import java.util.*;

class Solution {
    public void gameOfLife(int[][] board) {
        boolean[][] live = new boolean[board.length][board[0].length];

        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        
        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){

                int countliving = 0;
                for(int k=0; k<dx.length; k++){
                    int nx = i+dx[k];
                    int ny = j+dy[k];

                    if(nx<0 || nx>=board.length || ny<0 || ny>=board[0].length) continue;
                    if(board[nx][ny]==1) countliving++;
                }

                //rule4
                if(board[i][j]==0){
                    if(countliving==3) live[i][j]=true;
                }else{
                    if(countliving<2) continue;                 
                    else if(countliving==2 || countliving==3) live[i][j]=true;
                }
            }
        }

        for(int i=0; i<board.length; i++){
            for(int j=0; j<board[0].length; j++){

                if(live[i][j]) board[i][j] = 1;
                else board[i][j] = 0;
            }
        }

    }
}