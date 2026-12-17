class Solution {
    public int[] solution(String[] wallpaper) {
        
        int h = wallpaper.length;
        int w = wallpaper[0].length();
        
        char[][] arr = new char[h][w];
        
        for(int i=0; i<arr.length; i++){
            arr[i] = wallpaper[i].toCharArray();
        }
        
        int minW = w;
        int maxW = 0;
        int minH = h;
        int maxH = 0;
        
        for(int i=0; i<h; i++){
            for(int j=0; j<w; j++){
                if(arr[i][j] == '#'){
                    minW = Math.min(minW, j);
                    maxW = Math.max(maxW, j);
                    minH = Math.min(minH, i);
                    maxH = Math.max(maxH, i);
                }
            }
        }
        
        int answer[] = {minH, minW, maxH+1, maxW+1};
        
        return answer;
    }
}