import java.util.*;

class Solution {
    public int solution(int[] topping) {
        int answer = 0;
        int n = topping.length;
        
        int[] rightCount = new int[100001];
        for(int t : topping) rightCount[t]++;
        
        boolean[] leftSeen = new boolean[100001];
        int leftDistinct = 0;
        int rightDistinct = 0;
        for(int c : rightCount) if(c>0) rightDistinct++;
        
        for(int i = 0;i<n-1;i++)  {
            int t = topping[i];
            
            if(!leftSeen[t]) {
                leftSeen[t] = true;
                leftDistinct++;
            }
            
            rightCount[t]--;
            if(rightCount[t] == 0) {
                rightDistinct--;
            }
            
            if(leftDistinct == rightDistinct) answer++;
        }
        
        return answer;
    }
}