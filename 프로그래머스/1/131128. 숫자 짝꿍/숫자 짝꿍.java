import java.util.*;

class Solution {
    public String solution(String X, String Y) {
        
        int indexX = X.length()-1;
        int indexY = Y.length()-1;
        
        StringBuilder sb = new StringBuilder();
        
        char[] arrX = X.toCharArray();
        char[] arrY = Y.toCharArray();
        
        String answer = "";
        
        Arrays.sort(arrX);
        Arrays.sort(arrY);
        
        while(indexX >= 0 && indexY >= 0){
            char x = arrX[indexX];
            char y = arrY[indexY];
            if(x > y){
                while(indexX >= 0 && x == arrX[indexX]) indexX--;
            }else if(x < y){
                while(indexY >= 0 && y == arrY[indexY]) indexY--;
            }else{
                sb.append(arrX[indexX]);
                indexX--;
                indexY--;
                if(x == '0' && sb.length() == 1) break; 
            }
        }
        
        answer = sb.toString();
        if(sb.length() == 0) answer = "-1";

        return answer;
    }
}