import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
        int answer = 0;
        
        Stack<Integer> passed = new Stack<>();
        Queue<Integer> driving = new LinkedList<>();
        Queue<Integer> waiting = new LinkedList<>();
        Queue<Integer> timer = new LinkedList<>();
        
        for(int i : truck_weights) {
            waiting.add(i);
        }
        int sum = 0;
        
        while(!driving.isEmpty() || !waiting.isEmpty()) {
            answer++;
           // if(answer >15) break;
            
            
            
            while(true) {
                if(!timer.isEmpty() && timer.peek() == answer) {
                    timer.poll();
                    passed.add(driving.poll());
                } else {
                    break;
                }
            }
            
            
           
            
            //waiting이 비었을때
            
            
            //driving, waiting 있을때 더 들어갈수있는지
            if(!driving.isEmpty() && !waiting.isEmpty()) {
                sum = 0;
                for(int i : driving) {
                    sum+= i;
                }
                if(sum + waiting.peek() <=weight) {
                    driving.add(waiting.poll());
                    timer.add(answer+bridge_length);
                }
            }
            
            // driving이 비었을때
            if(driving.isEmpty() && !waiting.isEmpty()) {
                driving.add(waiting.poll());
                timer.add(answer+bridge_length);
            }
            
            //System.out.print(passed+" "+driving+" "+waiting+"       "+timer);
            //System.out.println();
        }
        
        
        
        return answer;
    }
}