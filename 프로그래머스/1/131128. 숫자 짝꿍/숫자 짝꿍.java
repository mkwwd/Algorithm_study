import java.util.*;

class Solution {
    public String solution(String X, String Y) {
        
        int maxX = X.length();
        int maxY = Y.length();
        int indexX = 0;
        int indexY = 0;
        
        StringBuilder sb = new StringBuilder();
        
        String[] arrX = X.split("");
        String[] arrY = Y.split("");
        
        String answer = "";
        
        Arrays.sort(arrX, Collections.reverseOrder());
        Arrays.sort(arrY, Collections.reverseOrder());
        
        while(indexX < maxX && indexY < maxY){
            int x = Integer.parseInt(arrX[indexX]);
            int y = Integer.parseInt(arrY[indexY]);
            if(x > y){
                while(indexX < maxX && x == Integer.parseInt(arrX[indexX])) indexX++;
            }else if(x < y){
                while(indexY < maxY && y == Integer.parseInt(arrY[indexY])) indexY++;
            }else{
                sb.append(arrX[indexX]);
                indexX++;
                indexY++;
                if(x == 0 && sb.length() == 1) break; 
            }
        }
        
        answer = sb.toString();
        if(sb.length() == 0) answer = "-1";

        return answer;
    }
}