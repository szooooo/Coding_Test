import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
5일동안 연속하는 8일중  20일 휴가 == 14
5일동안 연속하는 8일중에 17일 휴가다  == 17

20일중 8칸 1일 시작부터 13일 시작

개어렵네 뭐라는건지 알아먹을수가없네

20일동안 휴가인데 연속하는 8일중 5일 쓸 수 있다
연속하는 1~8 에서 1~5캠핑하고 9~16중에 또 5일하고
17~20 에서 4일 더하면
14일인건가

17일은
8로 나누면 2고 2*5 해서 10에다가
17%8 하면 1이니까
10 + 1 = 11인가



 */

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int num = 1;
        while (true) {
            st = new StringTokenizer(br.readLine());
            int L = Integer.parseInt(st.nextToken());
            int P = Integer.parseInt(st.nextToken());
            int V = Integer.parseInt(st.nextToken());
            if(L==0 && P==0 && V==0) break;

            int answer = (V / P) * L + Math.min((V % P),L);
            System.out.printf("Case %d: %d\n",num, answer);
            num++;
        }
    }
}
