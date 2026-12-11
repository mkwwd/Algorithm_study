class Solution {
    public String solution(int[] numbers, String hand) {
        
        int x[] = {3, 0, 0, 0, 1, 1, 1, 2, 2, 2};
        int y[] = {1, 0, 1, 2, 0, 1, 2, 0, 1, 2};
        
        int left[] = {3, 0};
        int right[] = {3, 2};
        
        StringBuilder sb = new StringBuilder();
        
        for(int i=0; i<numbers.length; i++){
            int press = numbers[i];
            int lenLeft = Math.abs(left[0] - x[press])+Math.abs(left[1] - y[press]);
            int lenRight = Math.abs(right[0] - x[press]) + Math.abs(right[1] - y[press]);
            if(press == 1 || press == 4 || press == 7){
                sb.append("L");
                left[0] = x[press];
                left[1] = y[press];
            }else if(press == 3 || press == 6 || press == 9){
                sb.append("R");
                right[0] = x[press];
                right[1] = y[press];
            }else{
                if(lenLeft < lenRight){
                    sb.append("L");
                    left[0] = x[press];
                    left[1] = y[press];
                }else if(lenLeft > lenRight){
                    sb.append("R");
                    right[0] = x[press];
                    right[1] = y[press];
                }else{
                    if(hand.equals("left")){
                        sb.append("L");
                        left[0] = x[press];
                        left[1] = y[press];
                    }else{
                        sb.append("R");
                        right[0] = x[press];
                        right[1] = y[press];
                    }
                }
            }
        }
        
        String answer = sb.toString();
        return answer;
    }
}