import java.util.*;

class Solution {
    public String[] solution(String[] files) {
                    
        File[] list = new File[files.length];
        
        for(int i = 0;i<files.length;i++) {
            String[] temp = new String[2];
            
            int start = 0;
            int end;
            
            for(int j = 0; j<2;j++) {
                end = split(start, files[i]);
                temp[j] = files[i].substring(start, end);
                start = end;
            }
            list[i] = new File(i, temp[0], temp[1], files[i]);
        }
        
        Arrays.sort(list, (o1,o2) -> {
            if(!o1.head.toUpperCase().equals(o2.head.toUpperCase())) {
                return o1.head.compareTo(o2.head);
            } else if(o1.num != o2.num) {
                return o1.num-o2.num;
            } else {
                return o1.idx - o2.idx;
            }
        });
        
        String[] answer = new String[files.length];
        int i = 0;
        for(File f : list) {
            answer[i++] = f.filename;
        }
        
        
        return answer;
    }
    
    public static int split(int i, String filename) {
        boolean isNum = filename.charAt(i)>='0' && filename.charAt(i)<='9';
        for(;i<filename.length();i++) {
            if(isNum != (filename.charAt(i)>='0' && filename.charAt(i)<='9')) {
                break;
            }
        }
        return i;
    }
}



class File {
    int idx;
    String head;
    int num;
    String filename;
    public File(int idx, String head, String number, String filename) {
        this.idx = idx;
        this.head = head.toUpperCase();
        this.num = Integer.parseInt(number);
        this.filename = filename;
    }
}