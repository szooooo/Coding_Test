class Solution {
    public int[] solution(int n) {
        
        
        int[][] arr = new int[n][n];
        
        
        int i = 0;
        int j = 0;
        int num = 1;
        int direction = 0;
        int end = 0;
        
        
        for(int k = 1;k<=n;k++) {
            end +=k;
        }
        int[] answer = new int[end];

        while(true) {
            arr[i][j] = num;

            
            int ni = i;
            int nj = j;
            
            if(direction == 0) {
                ni++;
            } else if(direction == 1) {
                nj++;
            } else if(direction == 2) {
                ni--;
                nj--;
            }
            if(ni<0 ||ni>=n||nj<0||nj>=n||arr[ni][nj] != 0) {
                direction=(direction+1)%3;
                
                ni = i;
                nj = j;

                if(direction == 0) {
                    ni++;
                } else if(direction == 1) {
                    nj++;
                } else if(direction == 2) {
                    ni--;
                    nj--;
                }
            } 
            
            
            i = ni;
            j = nj;
            
            
            
            
            if(num == end) break;

            num++;
            
        }
        
        int idx = 0;
        for(int s = 0;s<n;s++) {
            for(int k = 0;k<n;k++) {
                if(arr[s][k]==0) continue;
                answer[idx++]=arr[s][k];
            }
        }
        
        
        return answer;
    }
}