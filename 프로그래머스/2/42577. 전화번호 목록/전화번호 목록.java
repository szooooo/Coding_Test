import java.util.*;

class Solution {
    public boolean solution(String[] phone_book) {
        boolean answer = true;
        
        Arrays.sort(phone_book, (a,b) -> a.length() -b.length());
        Set<String> seen = new HashSet<>();
        
        for(String number : phone_book) {
            for(int j = 1;j<number.length();j++) {
                if(seen.contains(number.substring(0,j))){
                    return false;
                }
            }
            seen.add(number);
        }
        
        return answer;
    }
}