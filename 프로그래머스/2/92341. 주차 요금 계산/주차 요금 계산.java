import java.util.*;
class Solution {
    public int[] solution(int[] fees, String[] records) {
        int[] answer = {};
        
        String[] temp = new String[3];
        
        int[] time = new int[records.length];
        String[] car_num = new String[records.length];
        String[] status = new String[records.length];
        int[] sum = new int[records.length];
        
        for(int i = 0;i<records.length;i++){
            temp = records[i].split(" ");
            
            String[] a = temp[0].split(":");
            
            int b = Integer.parseInt(a[0]);
            int c = Integer.parseInt(a[1]);
            
            time[i] = b*60+c;
            car_num[i]=temp[1];
            status[i] = temp[2];            
        }
        
        Map<String, Integer> map = new HashMap<>();        
        Map<String, Integer> total = new TreeMap<>();      
        
        for(int i = 0; i<records.length;i++) {
            if(status[i].equals("IN")) {
                map.put(car_num[i], time[i]);
                total.putIfAbsent(car_num[i], 0);
            } else { 
                int inTime = map.get(car_num[i]);
                total.put(car_num[i], total.get(car_num[i]) + (time[i] - inTime));
                map.remove(car_num[i]);
            }
        }
        
        for(String key : map.keySet()) {
            total.put(key, total.get(key) + (23*60+59 - map.get(key)));
        }
        
        answer = new int[total.size()];
        int idx = 0;
        for(int t : total.values()) {
            int fee = fees[1];
            if(t > fees[0]) {
                fee += (int)Math.ceil((double)(t - fees[0]) / fees[2]) * fees[3];
            }
            answer[idx++] = fee;
        }
        
        return answer;
    }
}