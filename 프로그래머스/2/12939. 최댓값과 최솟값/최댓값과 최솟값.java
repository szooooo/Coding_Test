

class Solution {
    public String solution(String s) {
        
        String[] arr = s.split(" ");
        int max = Integer.parseInt(arr[0]);
        int min = Integer.parseInt(arr[0]);
        
        for(int i = 0;i<arr.length;i++) {
            int temp = Integer.parseInt(arr[i]);
            if(max<temp) max = temp;
            if(min>temp) min = temp;
        }
        
        return min+" "+max;
    }
}