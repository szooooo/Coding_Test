import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public int solution(int m, int n, String[] board) { 
        int answer = 0;
        char[][] arr = new char[m][n];
        
        for(int i = 0;i<m;i++) {
            for(int j = 0;j<n;j++) {
                arr[i][j] = board[i].charAt(j);
            }
        }
        int sum = 0;
        int cnt = 0;
        while(true) {
            cnt = find_2x2(arr);
            if(cnt == 0) break;
            
            sum+=cnt;
            update(arr);
        }
        answer = sum;
        
        return answer;
    }
    
    int find_2x2(char[][] arr) {
        int cnt = 0;
        boolean[][] tf = new boolean[arr.length][arr[0].length];
        
        for(int i = 0; i<arr.length-1;i++) {
            for(int j = 0; j<arr[0].length-1;j++) {
                char a = arr[i][j];
                char b = arr[i][j+1];
                char c = arr[i+1][j];
                char d = arr[i+1][j+1];
                if(a!=' ' && a==b && b==c && c==d) {
                    tf[i][j] = true;
                    tf[i][j+1] = true;
                    tf[i+1][j] = true;
                    tf[i+1][j+1] = true;
                }
            }
        }
        
        for(int i = 0; i<arr.length;i++) {
            for(int j = 0; j<arr[0].length;j++) {
                if(tf[i][j]) {
                    arr[i][j] = ' ';
                    cnt++;
                }
            }
        }
        return cnt;
    }

    void update(char[][] arr) {
        Queue<Character> q = new LinkedList<>();
        
        for(int k = 0;k<arr[0].length;k++) {
            for(int i = arr.length-1;i>=0;i--) {
                if(arr[i][k] == ' ') {
                    continue;
                }
                q.add(arr[i][k]);
            }
            
            for(int i = arr.length-1;i>=0;i--) {
                if(q.isEmpty()) {
                    arr[i][k] = ' ';
                } else {
                    arr[i][k] = q.poll();
                }
            }
        }
    }
}