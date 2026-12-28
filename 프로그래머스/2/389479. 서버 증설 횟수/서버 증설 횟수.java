class Solution {
    public int solution(int[] players, int m, int k) {
        int answer = 0;
        
        int[] added = new int[players.length];
        int current = 0;
        
        for(int i = 0;i<players.length;i++) {
            if(i>=k) {
                current -= added[i-k];
            }
            int required = players[i]/m;

            if(required > current) {
                int temp = required - current;

                answer += temp;

                current += temp;

                added[i] = temp;

            }
        }
        
        
        
        return answer;
    }
}