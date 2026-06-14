class Solution {
    public String solution(String s) {
        String answer = "";
        boolean isFirst = true;
        String[] arr = s.split("");
        
        for(String temp : arr) {
            if(temp.equals(" ")) {
                answer+=temp;
                isFirst = true;
            } else {
                if(isFirst) {
                    answer += temp.toUpperCase();
                    isFirst = false;
                } else {
                    answer += temp.toLowerCase();
                }
            }
            
        }
        
        return answer;
    }
}