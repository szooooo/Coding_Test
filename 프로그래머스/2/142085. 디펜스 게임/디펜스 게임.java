import java.util.PriorityQueue;


class Solution {
    public int solution(int n, int k, int[] enemy) {
        int answer = 0;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int i : enemy) {
            pq.add(i);
            answer++;
            
            if(pq.size() > k) {
                int num = pq.poll();

                if(n<num) {
                    answer--;
                    break;
                }
                n-=num;
            } 
        }
        
        
        
        
        return answer;
    }
}