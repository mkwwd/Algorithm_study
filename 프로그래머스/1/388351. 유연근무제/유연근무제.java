class Solution {
    public int solution(int[] schedules, int[][] timelogs, int startday) {
        
        int people = schedules.length;
        
        int success[] = new int[people];
        
        for(int i=0; i<schedules.length; i++){
            int time = schedules[i]+10;
            if(time%100 >= 60){
                time += 100;
                time -= 60;
            }
            schedules[i] = time;
        }
        
        int h = timelogs.length;
        int w = timelogs[0].length;
        
        for(int i=0; i<w; i++){
            if(startday%7 == 0 || startday%7 == 6) {
                startday++;
                continue;
            }
            for(int j=0; j<h; j++){
                if(timelogs[j][i] > schedules[j]) success[j] --;
            }
            startday++;
        }
        
        int answer = 0;
        
        for(int i=0; i<success.length; i++){
            if(success[i] == 0) answer++;
        }
        
        return answer;
    }
}