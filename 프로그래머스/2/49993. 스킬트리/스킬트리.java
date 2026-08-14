import java.util.*;

class Solution {
    public int solution(String skill, String[] skill_trees) {
        int answer = 0;
        
        for(String s : skill_trees) {
            int idx = 0;
            boolean valid = true;
            
            for(int i = 0; i<s.length();i++) {
                char c = s.charAt(i);
                
                if(skill.indexOf(c)==-1) continue;
                
                if(idx<skill.length() && c == skill.charAt(idx)) {
                    idx++;
                } else {
                    valid = false;
                    break;
                }
            }
            if(valid) answer++;
        }
        
        
        //indexOf(char) 함수는 char와 같은 값이 없다면 -1을 반환한다 !
        return answer;
    }
}