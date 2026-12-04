import java.util.*;

class Solution {
    
    static int answer;
    static HashMap<Character, Integer> hash = new HashMap<>(); 
    static char list[] = {'A', 'C', 'F', 'J', 'M', 'N', 'R', 'T'};
    static boolean check[] = new boolean[8];
    
    public int solution(int n, String[] data) {
        
        answer = 0;
        
        makeRow(n, data, 0);
        
        return answer;
    }
    
    public void makeRow(int n, String[] data, int cnt){
        
        if(cnt == 8){
            if(isOk(n, data)) answer++;
            return;
        }
        
        for(int i=0; i<8; i++){
            if(check[i]) continue;
            hash.put(list[i], cnt);
            check[i] = true;
            makeRow(n, data, cnt+1);
            hash.remove(list[i]);
            check[i] = false;
        }
        
    }
    
    public boolean isOk(int n, String[] data){
        for(int i=0; i<n; i++){
            String info = data[i];
            int a = hash.get(info.charAt(0));
            int b = hash.get(info.charAt(2));
            int dis = Math.abs(a-b)-1;
            char what = info.charAt(3);
            int want = info.charAt(4) - '0';
            if(what == '='){
                if(dis != want) return false;
            }else if(what == '<'){
                if(dis >= want) return false;
            }else{
                if(dis <= want) return false;
            }
        }
        return true;
    }
}