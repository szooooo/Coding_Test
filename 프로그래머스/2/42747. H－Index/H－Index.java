class Solution {
    public int solution(int[] citations) {
        int answer = 0;
        int max = 0;
        for(int i : citations) {
            if(max<i) max = i;
        }
        
        if(max == 0) return answer;
        int cnt = 0;
        for(int i = 0; i<max; i++) {
            cnt = 0;
            for(int j = 0; j<citations.length;j++) {
                if(i<=citations[j]) {
                    cnt++;
                }
            }
            if(i>cnt) break;
            else answer = i;
        }
        
        
        return answer;
    }
}