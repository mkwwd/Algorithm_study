import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        String[] words = new String[n];
        for (int i = 0; i < n; i++)
            words[i] = br.readLine().trim();
        
        HashMap<String, Integer> group = new HashMap<>();

        for(int i=0; i<words.length; i++){
            char[] chars = words[i].trim().toCharArray();
            Arrays.sort(chars);
            String str = new String(chars);
            group.put(str, group.getOrDefault(str, 0) + 1);
        }

        int max = 0;

        for(int value : group.values()){
            max = Math.max(max, value);
        }

        System.out.println(max);
    }
}