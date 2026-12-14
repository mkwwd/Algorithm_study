import java.util.*;

class Solution {
    public int[][] solution(int[][] data, String ext, int val_ext, String sort_by) {
        Map<String, Integer> map = Map.of(
            "code", 0,
            "date", 1,
            "maximum", 2,
            "remain", 3
        );
        
        int extIndex = map.get(ext);
        int sortIndex = map.get(sort_by);
        
        int[][] answer = Arrays.stream(data)
            .filter(r -> r[extIndex] < val_ext).toArray(int [][] ::new);
        
        Arrays.sort(answer, (s1, s2) -> s1[sortIndex] - s2[sortIndex]);
        
        return answer;
    }
}