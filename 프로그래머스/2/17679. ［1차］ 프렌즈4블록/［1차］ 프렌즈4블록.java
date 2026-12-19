class Solution {
    public int solution(int m, int n, String[] board) {
        int answer = 0;
        char[][] arr = new char[m][n];
        for(int i = 0;i<m;i++) {
            for(int j = 0; j<n;j++) {
                arr[i][j] = board[i].charAt(j);
            }
        }
        while(true) {
            int count = find_2x2(arr);
            
            if(count == 0) break;
            
            answer += count;
            update_panel(arr);
        }
        
        
        
        
        return answer;
    }
    
    int find_2x2(char[][] arr) {
        boolean[][] check = new boolean[arr.length][arr[0].length];
        int count = 0;
        for(int i = 0;i<arr.length-1;i++) {
            for(int j = 0;j<arr[0].length-1;j++) {
                char a = arr[i][j];
                char b = arr[i][j+1];
                char c = arr[i+1][j];
                char d = arr[i+1][j+1];
                
                if(a!=' ' && a == b && b == c && c == d) {
                    // arr[i][j] = ' ';
                    // arr[i][j+1] = ' ';
                    // arr[i+1][j] = ' ';
                    // arr[i+1][j+1] = ' ';
                    check[i][j] = true;
                    check[i][j+1] = true;
                    check[i+1][j] = true;
                    check[i+1][j+1] = true;
                }
            }
        }
        
        for(int i = 0;i<arr.length; i++) {
            for(int j = 0;j<arr[0].length;j++) {
                if(check[i][j]) {
                    arr[i][j] = ' ';
                    count++;
                }
            }
        }
        
        return count;
        
    }
    
    char[][] update_panel(char[][] arr) {
        
        for(int k = 0; k<arr[0].length;k++) {
            String s = "";
            int cnt = 0;
            
            for(int i = arr.length-1;i>=0 ; i-- ) {
                if(arr[i][k] != ' ') s += arr[i][k];
            }
            
            int idx = arr.length - 1;
            
            for(int i = 0;i<s.length();i++) {
                arr[idx][k] = s.charAt(i);
                idx--;
            }
            
            while(idx >= 0) {
                arr[idx--][k] = ' ';
            }
        }
        
        return arr;
    }
}