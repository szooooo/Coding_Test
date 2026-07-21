import java.util.*;

class Solution {
    public int solution(int cacheSize, String[] cities) {
        int answer = 0;
        
        Set<String> set = new LinkedHashSet<>();
        
        if(cacheSize == 0) {
            return cities.length*5;
        }
        
        for(String str : cities) {
            str = str.toLowerCase();
           if(set.size()<cacheSize) {
               if(set.contains(str)) {
                   set.remove(str);
                   set.add(str);
                   answer+=1;
               } else {
                   set.add(str);
                   answer+=5;
               }
           } else if(!set.isEmpty()){
               if(set.contains(str)) {
                   set.remove(str);
                   set.add(str);
                   answer+=1;
               } else {
                   String oldest = set.iterator().next();
                   set.remove(oldest);
                   set.add(str);
                   answer+=5;
               }
           }
            
        }
        
        return answer;
    }
}