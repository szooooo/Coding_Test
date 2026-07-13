import java.util.*;

class Solution {
    public int[][] solution(int[][] arr1, int[][] arr2) {
        
        System.out.println(arr1.length);
        System.out.println(arr1[0].length);
        
        int arr1_col = arr1.length;
        int arr1_row = arr1[0].length;
        
        int arr2_col = arr2.length;
        int arr2_row = arr2[0].length; 
        int[][] answer = new int[arr1_col][arr2_row];
        int temp = 0;
        
        Deque<Integer> deque = new LinkedList<>();
        
        for(int k = 0; k<arr2_row;k++) {
            for(int i = 0; i<arr1_col;i++) {
                temp = 0;
                for(int j = 0; j<arr2_col; j++) {
                    temp += arr1[i][j]*arr2[j][k];
                }
                deque.add(temp);
            } 
        }
        
        for(int i = 0;i<arr2_row;i++) {
            for(int j = 0; j<arr1_col;j++) {
                answer[j][i] = deque.pop();
            }
        }
        
        
        
        
        return answer;
    }
}