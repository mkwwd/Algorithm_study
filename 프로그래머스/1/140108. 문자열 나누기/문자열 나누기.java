class Solution {
    public int solution(String s) {
        
        int xcnt = 0;
        int notx = 0;
        char x = 'a';
        int answer = 0;
        
        for(int i=0; i<s.length(); i++){
            if(xcnt == 0){
                x = s.charAt(i);
                xcnt++;
                continue;
            }
            if(x == s.charAt(i)) xcnt++;
            else notx++;
            
            if(xcnt == notx){
                answer++;
                xcnt = 0;
                notx = 0;
            }
        }
        
        if(xcnt !=0 || notx != 0) answer++;
        
        return answer;
    }
}