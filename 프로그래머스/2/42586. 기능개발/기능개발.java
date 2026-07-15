import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
        int[] answer;
        
        LinkedList<Integer> list = new LinkedList<>();
        
        
        for(int i = 0; i<progresses.length;i++) {
            int dis = 100-progresses[i];
            int cnt = 0;
            int day = 0;
            if(dis%speeds[i]==0) day = dis/speeds[i];
            else day = (dis/speeds[i])+1;
            
            list.add(day);
        }
        
        List<Integer> result = new ArrayList<>();
        int maxDay = list.poll();
        int cnt = 1;
        
        while(!list.isEmpty()) {
            int day = list.poll();
            if(day <= maxDay) {
                cnt++;
            } else {
                result.add(cnt);
                maxDay = day;
                cnt = 1;
            }
        }
        
        result.add(cnt);
        
        answer = new int[result.size()];
        for(int i = 0 ; i<answer.length;i++) {
            answer[i] = result.get(i);
        }
        
        
        return answer;
    }
}