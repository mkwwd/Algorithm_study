import java.util.*;

class Solution {
    
    public int answer = 0;
    public boolean[] check;
    
    public int solution(int[] nums) {
        
        check = new boolean[nums.length];
        Combination(nums, 0, 0);

        return answer;
    }
    
    public void Combination(int[] nums, int st, int cnt){
        
        if(cnt == 3){
            int sum = 0;
            for(int i=0; i<nums.length; i++){
                if(check[i]) sum += nums[i];
            }
            if(isPrime(sum)) answer++;
            return;
        }
        
        for(int i=st; i<nums.length; i++){
            check[i] = true;
            Combination(nums, i+1, cnt+1);
            check[i] = false;
        }
    }
    
    public boolean isPrime(int sum){
        
        for(int i=2; i<=Math.sqrt(sum); i++){
            if(sum % i == 0) return false;
        }
        
        return true;
            
    }
}