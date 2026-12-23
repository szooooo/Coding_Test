import java.util.List;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Arrays;

class Solution {
    public long solution(int[] weights) {
        long answer = 0;
        
        Arrays.sort(weights);
        for(int i = 0; i<weights.length;i++) {
            for(int j = i;j<weights.length;j++) {
                if(i==j) continue;
                int a = weights[i];
                int b = weights[j];
                
                if(a*2 == b*3) answer++;
                if(a==b) answer++;
                if(a==b*2) answer++;
                if(a*3==2*b) answer++;
                if(a*2==b) answer++;
                if(a*3==4*b) answer++;
                if(4*a==3*b) answer++;
            }
            
          
        }
        
        return answer;
    }
}










/*
100 180 360 100 270

100 100 180 270 360

200 200 180 
    300 360
    400 540

300
400


*/