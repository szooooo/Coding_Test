import java.util.*;

class Solution {
    public int[] solution(int n, String[] words) {
        int[] answer = {0, 0};

        
        Map<String, Integer> map = new HashMap<>();
        
        for(int i = 0; i<words.length;i++) {
            if(i != 0) {
                String s1 = words[i-1];
                String s2 = words[i];
                
                char last = s1.charAt(s1.length()-1);
                char first = s2.charAt(0);
                
                if(map.containsKey(s2) || last != first) {
                    answer[0] = (i%n)+1;
                    answer[1] = (i/n)+1;
                    
                    return answer;
                }
            }
            map.put(words[i], 1);
        }
        
        // [실행] 버튼을 누르면 출력 값을 볼 수 있습니다. 
        System.out.println("Hello Java");

        return answer;
    }
}