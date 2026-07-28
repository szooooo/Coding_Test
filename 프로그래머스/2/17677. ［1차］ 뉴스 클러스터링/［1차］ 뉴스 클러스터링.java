import java.util.*;

class Solution {
    
    boolean check(String str) {
        for(int i = 0;i<2;i++) {
            char c = str.charAt(i);
            if(c<'a'||c>'z') return false;
        }
        return true;
    }
    
    public int solution(String str1, String str2) {
        int answer = 0;
        
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        
        Map<String, Integer> map1 = new HashMap<>();
        Map<String, Integer> map2 = new HashMap<>();
        
        for(int i= 0;i<str1.length()-1;i++) {
            String temp = str1.substring(i,i+2);
            if(!check(temp)) continue;
            map1.merge(temp, 1, Integer::sum);
        }
        for(int i= 0;i<str2.length()-1;i++) {
            String temp = str2.substring(i,i+2);
            if(!check(temp)) continue;
            map2.merge(temp, 1, Integer::sum);
        }
        
        Set<String> keys = new HashSet<>();
        keys.addAll(map1.keySet());
        keys.addAll(map2.keySet());
        
        int inter = 0, union = 0;
        for(String key : keys) {
            int c1 = map1.getOrDefault(key, 0);
            int c2 = map2.getOrDefault(key, 0);
            inter += Math.min(c1, c2);
            union += Math.max(c1, c2);
        }
        
        if(union == 0) return 65536;
        return (int)((double)inter/union*65536);
    }
}