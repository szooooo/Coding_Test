import java.util.Map;
import java.util.*;

class Solution {
    StringBuilder sb = new StringBuilder();
    
    public String[] solution(String[] orders, int[] course) {
        String[] answer = {};
        List<String> result = new ArrayList<>();
        
        
        
        for(int target : course) {
            Map<String, Integer> map = new HashMap<>();

            for(String order : orders) {                
                char[] arr = order.toCharArray();
                Arrays.sort(arr);
                order = new String(arr);

                
                combination(order, 0,0,target,map);

            }
            
            int max = 0;
            
            for(Map.Entry<String, Integer> entry : map.entrySet()) {
                max = Math.max(max, entry.getValue());
            }
            
            if(max >=2) {
                for(Map.Entry<String, Integer> entry : map.entrySet()) {
                    if(entry.getValue() == max) {
                        result.add(entry.getKey());
                    }
                }
            }
            
            
        }
        
        Collections.sort(result);
        return result.toArray(new String[0]);
    }
    
    void combination(String order, int start, int depth, int target,Map<String, Integer> map) {
        if(depth == target) {
            String menu = sb.toString();
            map.put(menu, map.getOrDefault(menu, 0) + 1);
            
            return;
        }
        
        for(int i = start; i<order.length();i++) {
            
            sb.append(order.charAt(i));

            combination(order, i+1,depth+1 ,target,map);
            
            sb.deleteCharAt(sb.length()-1);
        }
    }
}