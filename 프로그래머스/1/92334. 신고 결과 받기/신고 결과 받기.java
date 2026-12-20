import java.util.*;

class Solution {
    public int[] solution(String[] id_list, String[] report, int k) {
        
        int n = id_list.length;
        
        boolean block[][] = new boolean[n][n];
        
        HashMap<String, Integer> number = new HashMap<>();
        
        int[] cnt = new int[n];
        
        for(int i=0; i<n; i++){
            number.put(id_list[i], i);
        }
        
        for(int i=0; i<report.length; i++){
            String input[] = report[i].split(" ");
            int from = number.get(input[0]);
            int to = number.get(input[1]);
            if(block[from][to]) continue;
            block[from][to] = true;
            cnt[to] ++;
        }
        
        int[] answer = new int[n];
        
        for(int i=0; i<n; i++){
            if(cnt[i] < k) continue;
            for(int j=0; j<n; j++){
                if(block[j][i]) answer[j]++;
            }
        }
        
        return answer;
    }
}