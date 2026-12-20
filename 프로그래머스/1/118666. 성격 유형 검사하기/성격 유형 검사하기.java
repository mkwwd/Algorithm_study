import java.util.*;

class Solution {
    public String solution(String[] survey, int[] choices) {
        
        HashMap<Character, Integer> map = new HashMap<>(Map.of(
            'R', 0,
            'T', 0,
            'C', 0,
            'F', 0,
            'J', 0,
            'M', 0,
            'A', 0,
            'N', 0
        ));
        
        int[] score = {0, 3, 2, 1, 0, 1, 2, 3};
        
        for(int i=0; i<survey.length; i++){
            char a = survey[i].charAt(0);
            char b = survey[i].charAt(1);
            int choose = choices[i];
            if(choose < 4){
                map.put(a, map.get(a) + score[choose]);
            }else if(choose > 4){
                map.put(b, map.get(b) + score[choose]);
            }
        }
        
        String answer = "";
        
        answer += (map.get('R') >= map.get('T')? 'R':'T');
        answer += (map.get('C') >= map.get('F')? 'C':'F');
        answer += (map.get('J') >= map.get('M')? 'J':'M');
        answer += (map.get('A') >= map.get('N')? 'A':'N');
        
        return answer;
    }
}