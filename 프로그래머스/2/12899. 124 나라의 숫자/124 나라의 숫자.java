import java.util.*;

class Solution {
    public String solution(int n) {
        String answer = "";
        List<Integer> list = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        
        while(n>0) {
            
            int remainder = n%3;
            
            n /=3;
            
            if(remainder == 0) {
                remainder = 4;
                n--;
            } 
            
            list.add(remainder);

        }
        
        
        Collections.reverse(list);
        
        //System.out.println(list);
        for(int i : list) {
            sb.append(i);
        }
        answer = sb.toString();
        
        return answer;
    }
}

/*
1,2,3,4,5
1,2,4,11,12

6   7   8   9   10
14  21  22  24  41 

//3진수라면
6/3 = 2 ...0
2/3 = 2

10/3 = 3... 1
3/3 = 1 ... 0
1/3 = 1
-> 101

1->1,2->2, 10->4

//4진수라면
10/4 = 2...2
2/4 = 2
-> 22
1   2   3   4   5   6   7   8   9   10
1   2   3   10  11  12  13  20  21  22  
1   2   4   11  12  14  21  22  24  41



10/2 = 5... 0
5/2 = 2... 1
2/2 = 1... 0
1/2 = 1






*/