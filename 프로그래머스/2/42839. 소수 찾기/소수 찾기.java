import java.util.*;
import java.lang.Math.*;

class Solution {
    
    private Set<Integer> results = new HashSet<>();
    private boolean[] visited;
    private int[] digits;
    
    public int solution(String numbers) {
        int answer = 0;
        visited = new boolean[numbers.length()];
        
        digits = SplitStringToNumber(numbers);
        CreatePossibleNumber("");
        for(int i : results) {
            if(CheckPrimeNumber(i)) answer++;
        }
        
        return answer;
    }
    
    private boolean CheckPrimeNumber(int n) {
        
        if(n<=1) {
            return false;
        }
        
        for(int i = 2;i<=Math.sqrt(n);i++) {
            if(n%i == 0) return false;    
        }
        
        return true;
    }
    
    private void CreatePossibleNumber(String current) {
        if(!current.equals("")) {
            results.add(Integer.parseInt(current));
        }
        
        for(int i = 0;i<digits.length;i++) {
            if(visited[i]) continue;
            visited[i] = true;
            CreatePossibleNumber(current+digits[i]);
            visited[i] = false;
        }
        
        
    } 
    
    //String에서 각 숫자로 분리시키기
    private int[] SplitStringToNumber(String num) {
        int[] EachNum = new int[num.length()];
        
        for(int i = 0;i<num.length();i++) {
            EachNum[i] = num.charAt(i)-'0';
        }
        
        return EachNum;
    }
}