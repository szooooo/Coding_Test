import java.util.*;

class Solution {
    public String solution(String m, String[] musicinfos) {
        String answer = "";
        int max = Integer.MIN_VALUE;
        List<String> list = new ArrayList<>();
        m = m.replace("C#", "c")
                    .replace("D#", "d")
                    .replace("F#", "f")
                    .replace("G#", "g")
                    .replace("A#", "a");
        
        //시간에 따라 연주되는 악보만들기
        for(String s : musicinfos) {
            
            String temp = "";
            String[] infos = s.split(",");
            
            String startTime = infos[0];
            String endTime = infos[1];
            String name = infos[2];
            String content = infos[3];
            
            //전처리
            content = content.replace("C#", "c")
                    .replace("D#", "d")
                    .replace("F#", "f")
                    .replace("G#", "g")
                    .replace("A#", "a");
            
            
            
            String[] StartTimeSplitByColon = startTime.split(":");
            String[] EndTimeSplitByColon = endTime.split(":");
            
            int timeDiff = Integer.parseInt(EndTimeSplitByColon[0])*60+Integer.parseInt(EndTimeSplitByColon[1])-(Integer.parseInt(StartTimeSplitByColon[0])*60+Integer.parseInt(StartTimeSplitByColon[1]));
            
            char[] c = new char[timeDiff];
            
            for(int i = 0;i<timeDiff;i++) {
                c[i] = content.charAt(i%content.length());
                temp+=c[i];
                //System.out.print(c[i] +" ");
            }
            
                
            //악보에서 m찾기
            int loc = temp.indexOf(m);
            System.out.println(loc);
            
            if(loc != -1 &&timeDiff>max) {
                max = timeDiff;
                answer = name;
            }
        }
                
        if(max == Integer.MIN_VALUE) {
            answer = "(None)";
        }
        
        return answer;
    }
}