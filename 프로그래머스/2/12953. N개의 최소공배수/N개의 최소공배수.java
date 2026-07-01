class Solution {
    public int solution(int[] arr) {
        int answer = 0;
        int mul = 1;
        for(int i : arr) {
            mul *= i;
        }
        boolean tf = false;
        for(int i = 1;i<=i;i++) {
            tf = true;
            for(int j = 0; j<arr.length;j++) {
                if(i%arr[j] != 0) {
                    tf = false;
                    continue;
                }
            }
            if(tf == true) return i;
        }
    
        
        return answer;
    }
}