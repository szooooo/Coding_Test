import java.util.Set;
import java.util.HashSet;

class Solution {
    public int solution(int[] arrayA, int[] arrayB) {
        int answer = 0;
//         Set<Integer> set1 = new HashSet<>();
        
//         for(int j = 1;j<=arrayA[0];j++) {
//             if(arrayA[0]%j == 0) {
//                 set1.add(j);
//             }
//         }
        
//         for(int i = 1;i<arrayA.length;i++) {
//             Set<Integer> set2 = new HashSet<>();
            
//             for(int j = 1;j<=arrayA[i];j++) {
//                 if(arrayA[i]%j==0) {
//                     set2.add(j);
//                 }
//             }
//             set1.retainAll(set2);
//         }
//         System.out.println(set1);
        
//         Set<Integer> set3 = new HashSet<>();
        
//         for(int j = 1;j<=arrayB[0];j++) {
//             if(arrayB[0]%j == 0) {
//                 set3.add(j);
//             }
//         }
        
//         for(int i = 1;i<arrayB.length;i++) {
//             Set<Integer> set4 = new HashSet<>();
            
//             for(int j = 1;j<=arrayB[i];j++) {
//                 if(arrayB[i]%j==0) {
//                     set4.add(j);
//                 }
//             }
//             set3.retainAll(set4);
//         }
//         System.out.println(set3);
        
//         for(int num : set1) {
//             boolean check = true;
            
//             for(int i = 0;i<arrayB.length;i++) {
//                 if(arrayB[i]%num==0) {
//                     check = false;
//                     break;
//                 }
//             }
            
//             if(check) {
//                 answer = Math.max(answer, num);
//             }
//         }
        
        
        int temp1 = arrayA[0];
        for(int i: arrayA) {
            temp1 = gcd(temp1, i);
        }
        
        int temp2 = arrayB[0];
        for(int i: arrayB) {
            temp2 = gcd(temp2, i);
        }
        
        boolean check1 = true;
        for(int i : arrayB) {
            if(i%temp1 == 0) {
                check1 = false;
                break;
            }
        }
        
        boolean check2 = true;
        for(int i : arrayA) {
            if(i%temp2 == 0) {
                check2 = false;
                break;
            }
        }
        if(check1) {
            answer = Math.max(answer, temp1);
        }
        if(check2) {
            answer = Math.max(answer, temp2);
        }
        
        
        return answer;
    }
    
    int gcd(int a, int b) {
        if(b==0) return a;
        
        return gcd(b, a%b);
    }
}