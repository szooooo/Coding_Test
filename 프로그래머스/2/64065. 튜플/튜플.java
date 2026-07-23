import java.util.*;
import java.util.regex.*;

class Solution {
    
    
    public int[] solution(String s) {
        
        Pattern pattern = Pattern.compile("\\{([0-9,]+)\\}");
        Matcher matcher = pattern.matcher(s);
        
        List<int[]> groups = new ArrayList<>();
        while(matcher.find()) {
            String inner = matcher.group(1);
            String[] parts = inner.split(",");
            int[] nums = new int[parts.length];
            for(int i = 0; i<parts.length;i++) {
                nums[i] = Integer.parseInt(parts[i]);
            }
            groups.add(nums);
        }
        
        groups.sort((a,b) -> a.length-b.length);
        Set<Integer> seen = new HashSet<>();
        List<Integer> answerList = new ArrayList<>();
        

        for(int[] g : groups) {
            for(int num : g) {
                if(!seen.contains(num)) {
                    seen.add(num);
                    answerList.add(num);
                }
            }
        }
        int[] answer = new int[answerList.size()];

        for(int i = 0; i<answer.length;i++) {
            answer[i] = answerList.get(i);
        }
        
        return answer;
    }
}