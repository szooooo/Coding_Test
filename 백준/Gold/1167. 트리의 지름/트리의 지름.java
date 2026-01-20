import java.nio.Buffer;
import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main{

    static int V;
    static ArrayList<int []> tree[];

    static boolean[] visited;
    static int maxDist = 0;
    static int farthestNode = 0;


    public static void main(String[] args)throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int V = Integer.parseInt(br.readLine());
        StringTokenizer st;
        tree = new ArrayList[V+1];

        for(int i = 1; i <= V; i++){
            tree[i] =  new ArrayList<>();
        }

        /*
        입력 받기 구간 !
         */
         for(int i = 1; i <= V; i++){
            st = new StringTokenizer(br.readLine());
            int p = Integer.parseInt(st.nextToken());
            while(true) {
                int c = Integer.parseInt(st.nextToken());
                if(c != -1)  {
                    int w = Integer.parseInt(st.nextToken());
                    tree[p].add(new int[]{c,w});
                    tree[c].add(new int[]{p,w});
                } else {
                    break;
                }
            }
         }

         /*
         연산 구간 !
          */
        visited = new boolean[V+1];
        dfs(1,0);

        visited = new boolean[V+1];
        maxDist = 0;
        dfs(farthestNode, 0);

        System.out.println(maxDist);

    }

    static void dfs(int node, int distance) {
        visited[node] = true;

        if(distance > maxDist) {
            maxDist = distance;
            farthestNode = node;
        }

        for(int [] next : tree[node]) {
            if(!visited[next[0]]) {
                dfs(next[0], distance + next[1]);
            }
        }
    }
}

