class Solution {
    
    int zero = 0;
    int one = 0;
    
    public int[] solution(int[][] arr) {
        
        
        cut_4(arr,0,0,arr.length);
        int[] answer = new int[]{zero, one};
        return answer;
    }
    
    void cut_4(int[][] arr, int x, int y,int size) {
        
        
        int std = arr[x][y];
        boolean tf = true;
        for(int i = x;i<x+size;i++) {
            for(int j = y;j<y+size;j++) {
                if(std != arr[i][j]) {
                    tf = false;
                    break;
                }
            }
        }
        
        if(tf) {
            if(std == 0) zero++;
            else if(std == 1) one++;
            
            return;
        }
        
        cut_4(arr,x,y,size/2);
        cut_4(arr,x+size/2,y,size/2);
        cut_4(arr,x,y+size/2,size/2);
        cut_4(arr,x+size/2,y+size/2,size/2);
    
    }
}