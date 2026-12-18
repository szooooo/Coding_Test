class Solution {
    public int solution(String name) {
        int answer = 0;
    
        
        int sum = 0;
        int min = 0;
        for(int i = 0;i<name.length();i++) {
            char C = name.charAt(i);
            //System.out.println(Math.abs(C-'A'));
            int a = Math.abs(C-'A');
            int b = Math.abs('Z'-C+1);
            System.out.println(a+" "+ b);
            min = Math.min(a,b);
            sum+= min;
            
        }
        int i = 0;
        int dumb = name.length()-1;
        //A덩어리 빼기 - 한번만 빼면 어차피 나머지는 다 가야됨
        while(i<name.length()) {
            int j = i+1;
            
            while(j<name.length() && name.charAt(j) == 'A') {
                j++;
            }
            int a = i*2 + name.length() - j;
            int b = i + 2*(name.length() - j);
            dumb = Math.min(dumb, Math.min(a,b));
            i = j;
        }
        
        answer= sum + dumb;
        
        /*
        65 82
        A B C D E F G H I J K 
        L M N O P Q R S T U V
        W X Y Z
        */
        return answer;
    }
}