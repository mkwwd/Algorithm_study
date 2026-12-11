import java.util.*;

class Solution {
    public int solution(String str1, String str2) {
        List<String> list1 = new ArrayList<>();
        List<String> list2 = new ArrayList<>();
        
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        
        for (int i = 0; i < str1.length() - 1; i++) {
            String sub = str1.substring(i, i + 2);
            if (sub.matches("[a-z]{2}")) {
                list1.add(sub);
            }
        }
        
        for (int i = 0; i < str2.length() - 1; i++) {
            String sub = str2.substring(i, i + 2);
            if (sub.matches("[a-z]{2}")) {
                list2.add(sub);
            }
        }
        
        if (list1.isEmpty() && list2.isEmpty()) {
            return 65536;
        }
        
        int intersection = 0;
        int totalSize = list1.size() + list2.size();
        
        for (String s : list1) {
            if (list2.remove(s)) { 
                intersection++;
            }
        }
        
        int union = totalSize - intersection;
        
        double jaccard = (double) intersection / union;
        return (int) (jaccard * 65536);
    }
}