class Solution {
    public long[] solution(long[] numbers) {
        long[] answer = new long[numbers.length];
        for(int i= 0;i<numbers.length;i++) {
            long n = numbers[i];
            long bit = 1;
            while((n&bit) != 0) bit <<=1;
            n |= bit;
            n &= ~(bit>>1);
            answer[i] = n;
        }
        
        return answer;
    }
}