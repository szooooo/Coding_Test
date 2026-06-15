class Solution {
    boolean solution(String s) {
        boolean answer = false;

        int open = 0;
        int close = 0;
        
        String[] c = s.split("");
        for(String a : c) {
            if(a.equals("(")) {
                open++;
            } else {
                close++;
                if(close>open) return false;
            }
        }
        if(open == close) answer = true;
        
        return answer;
    }
}