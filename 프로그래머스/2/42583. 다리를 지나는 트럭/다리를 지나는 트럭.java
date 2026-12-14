import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

class Solution {
    
    
    
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        
        Stack<Integer> passed_truck = new Stack<>();
        Queue<Integer> driving = new LinkedList<>();
        Queue<Integer> waiting = new LinkedList<>();
        Queue<Integer> timer = new LinkedList<>();
        for(int i : truck_weights) {
            waiting.add(i); 
        }
        int sum = 0;
        while(!(waiting.isEmpty() && driving.isEmpty())) {
            answer++;
            sum = 0;
            
            
            if(!(timer.isEmpty())) {
                if(answer == timer.peek())  {
                    timer.poll();
                    passed_truck.push(driving.poll());
                }
            }
            
            for(int i : driving) {
                sum += i;
            }
            
            
            if(driving.size()==0&& !waiting.isEmpty()) {
                 driving.add(waiting.poll());
                timer.add(answer + bridge_length);
            } else if(waiting.size() == 0) {
                
            } else if(sum + waiting.peek() <= weight) {
                driving.add(waiting.poll());
                timer.add(answer + bridge_length);
             }
            
        }
        
        return answer;
    }
    
       
    
    
    
}