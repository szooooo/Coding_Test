import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    static List<Integer> answer;
    static List<Integer>[] list;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        answer = new ArrayList<>();
        list = new ArrayList[N+1];
        for (int i = 1; i < N + 1; i++) {
            list[i] = new ArrayList<>();
            int num = Integer.parseInt(br.readLine());
            list[i].add(num);
        }

        Stack<Integer> stack;

        for (int i = 1; i < N + 1; i++) {
            stack = new Stack<>();
            dfs(i,stack, i);
        }

        System.out.println(answer.size());
        Collections.sort(answer);
        for(int num : answer) {
            System.out.println(num);
        }
    }

    static void dfs(int index, Stack<Integer> stack, int order) {
        if(stack.size()>0 && index == order) {
            if(!answer.contains(order))
                answer.add(order);
            return;
        }
        for(int next : list[index]) {
            if(!stack.contains(next)) {
                stack.push(next);
                dfs(next, stack,order);
                stack.pop();
            }
        }
    }
}


