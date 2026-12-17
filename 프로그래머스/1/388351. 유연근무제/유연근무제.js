function solution(schedules, timelogs, startday) {
    
    var people = schedules.length;
    
    var success = Array(people).fill(true);
    
    for(let i=0; i<people; i++){
        var time = schedules[i] + 10
        if(time%100 >= 60){
            time += 100;
            time -= 60;
        }
        schedules[i] = time;
    }
    
    for(let i=0; i<7; i++){
        if(startday%7 == 6 || startday%7 == 0){
            startday++;
            continue;
        }
        for(let j=0; j<people; j++){
            
            if(timelogs[j][i] > schedules[j]) success[j] = false;
        }
        startday++;
    }
    
    var answer = 0;
    
    for(let i=0; i<success.length; i++){
        if(success[i]) answer++;
    }
    
    return answer;
}