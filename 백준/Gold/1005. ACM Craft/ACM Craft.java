import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;




public class Main {

    static int[] width,count,answer;
    static ArrayList<ArrayList<Integer>> graph;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;
        int T = Integer.parseInt(br.readLine());
        for(int i = 0; i < T; i++){
            st = new StringTokenizer(br.readLine(), " ");
            int N = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            width = new int[N+1];
            count = new int[N+1];
            graph = new ArrayList<>();
            for(int j = 0; j<=N;j++) {
                graph.add(new ArrayList<>());
            }

            st=new StringTokenizer(br.readLine()," ");
            for(int j = 1;j<=N;j++) {
                width[j] = Integer.parseInt(st.nextToken());
            }
            for(int j = 0; j<K;j++) {
                st = new StringTokenizer(br.readLine(), " ");
                int a = Integer.parseInt(st.nextToken());
                int b = Integer.parseInt(st.nextToken());
                count[b]++;
                graph.get(a).add(b);
            }
            int W = Integer.parseInt(br.readLine());
            Queue<Integer> q = new LinkedList<>();
            answer = new int[N+1];

            for(int j = 1;j<=N;j++) {
                answer[j] = width[j];
                if(count[j] == 0)
                    q.offer(j);
            }

            while(!q.isEmpty()){
                int cur = q.poll();

                for(int next : graph.get(cur)) {
                    answer[next] = Math.max(answer[next],answer[cur]+width[next]);
                    count[next]--;
                    if(count[next]==0)
                        q.offer(next);
                }
            }
            bw.write(answer[W]+"\n");

        }
        bw.flush();
        bw.close();
        br.close();



    }

}

