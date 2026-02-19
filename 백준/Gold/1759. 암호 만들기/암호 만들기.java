import java.util.*;
import java.io.*;
import java.lang.*;
import java.text.*;


public class Main {

    static int L, C;
    static char[] list;
    static char[] code;

    public static void main(String[] args) throws IOException {
        BufferedReader br =  new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine()," ");

        L = Integer.parseInt(st.nextToken());
        C = Integer.parseInt(st.nextToken());
        code = new char[L];
        list = new char[C];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < C; i++) {
            list[i] = st.nextToken().charAt(0);
        }

        Arrays.sort(list);

        Code(0,0);

    }

    //a c i s t w
    static void Code(int x, int idx) {
        if(idx == L) {
            if(isValid()) {
                System.out.println(code);
            }
            return;
        }

        for(int i = x;i<C;i++) {
            code[idx] = list[i];
            Code(i+1, idx+1);
        }
    }

    static boolean isValid() {
        int mo = 0;
        int ja = 0;

        for(char x : code) {
            if(x == 'a'||x=='e'||x=='i'||x=='o'||x=='u') {
                mo++;
            } else {
                ja++;
            }
        }

        if(mo>=1 && ja>=2) {
            return true;
        }
        return false;
    }


}


