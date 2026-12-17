function solution(wallpaper) {
    
    var h = wallpaper.length;
    var w = wallpaper[0].length;
    
    var arr = wallpaper.map(row => row.split(""));
    
    var minW = w;
    var maxW = 0;
    var minH = h;
    var maxH = 0;
    
    for(let i=0; i<h; i++){
        for(let j=0; j<w; j++){
            if(arr[i][j] == '#'){
                minW = Math.min(minW, j);
                maxW = Math.max(maxW, j);
                minH = Math.min(minH, i);
                maxH = Math.max(maxH, i);
            }
        }
    }
    
    var answer = [minH, minW, maxH+1, maxW+1];
    
    return answer;
}