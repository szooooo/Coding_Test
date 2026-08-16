import java.util.*;

class Solution {
    public String[] solution(String[] record) {

        //id값과 nickname을 매핑하고 수정된 값을 덮어써주는 HashMap사용
        Map<String, String> map = new HashMap<>();
        int size = 0;
        
        for(int i = 0;i<record.length;i++) {
            String[] temp = record[i].split(" ");
            
            if(temp[0].equals("Leave")) {
                size++;
                continue;
            } else if(temp[0].equals("Enter")) {
                size++;
                map.put(temp[1],temp[2]);
            } else {
                map.put(temp[1],temp[2]);
            }
        }    
        
        String[] answer = new String[size];
        int idx = 0;
        
        for(int i = 0;i<record.length;i++) {
            String[] temp = record[i].split(" ");
            
            if(temp[0].equals("Enter")) {
                String nickname = map.get(temp[1]);
                answer[idx++] = nickname+"님이 들어왔습니다.";
            } else if(temp[0].equals("Leave")) {
                String nickname = map.get(temp[1]);
                answer[idx++] = nickname+"님이 나갔습니다.";
            }
            
        }
        
        
        return answer;
    }
}