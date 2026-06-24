class Solution {
    public int solution(int n) {
        int answer = 0;
        int first = 0;
        int middle = 1;
        int last = 0;
        
        for(int i = 0;i<n; i++) {
            first = middle;
            middle = last;
            last = (first + middle)%1234567;
        }
        answer = last%1234567;
        System.out.println(answer);
        
                
        return answer;
    }
}