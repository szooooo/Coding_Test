class Solution {
    public int solution(String[][] book_time) {
        int answer = 0;
        
        int[] start = new int[book_time.length];
        int[] end = new int[book_time.length];
        
        //string 시간을 -> int 분단위로
        for(int i = 0;i<book_time.length;i++) {
            String[] s1 = book_time[i][0].split(":");
            String[] s2 = book_time[i][1].split(":");
            
            int a = Integer.parseInt(s1[0]);
            int b = Integer.parseInt(s1[1]);
            start[i] = a*60+b;
            
            int c = Integer.parseInt(s2[0]);
            int d = Integer.parseInt(s2[1]);
            end[i] = c*60+d;        
        }
        for(int i = 0;i<book_time.length;i++) {
            System.out.print(start[i]+" "+end[i]+"\n");
        }
        
        int[][] arr = new int[book_time.length][1450];
        
        //time-table만들기
        for(int i = 0;i<book_time.length;i++) {
            for(int j = start[i];j<end[i]+10;j++) {
                arr[i][j] = 1;
            }
        }
        
        //필요한 방 세기 
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int j = 0;j<1440;j++) {
            sum = 0;
            for(int i = 0;i<book_time.length;i++) {
                if(arr[i][j] == 1) sum++;
            }
            max = Math.max(sum, max);
        }
        answer = max;
        
        
        return answer;
    }
}