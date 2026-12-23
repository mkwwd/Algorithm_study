import java.util.*;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        
        HashMap<String, Integer> limit = new HashMap<>();
        
        int year = Integer.parseInt(today.substring(0, 4));
        int month = Integer.parseInt(today.substring(5, 7));
        int day = Integer.parseInt(today.substring(8));    
        
        for(int i=0; i<terms.length; i++){
            String info[] = terms[i].split(" ");
            limit.put(info[0], Integer.parseInt(info[1]));
        }
        
        Deque<Integer> que = new ArrayDeque<>();
        int now = year*12*28 + month*28 + day;
        
        for(int i=0; i<privacies.length; i++){
            int getYear = Integer.parseInt(privacies[i].substring(0, 4));
            int getMonth = Integer.parseInt(privacies[i].substring(5, 7));
            int getDay = Integer.parseInt(privacies[i].substring(8, 10));
            String type = privacies[i].substring(11);
            
            int getLimit = limit.get(type);                    
            int get = getYear*12*28 + (getMonth+getLimit)*28 + getDay -1;

            if(now > get) que.add(i+1);
        }
        
        int[] answer = new int[que.size()];
        
        for(int i=0; i<answer.length; i++){
            answer[i] = que.poll();
        }
        
        return answer;
    }
}