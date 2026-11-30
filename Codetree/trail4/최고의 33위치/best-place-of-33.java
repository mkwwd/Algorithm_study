import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
        
        int max = 0;

        for(int i=1; i<n-1; i++){
            for(int j=1; j<n-1; j++){
                int cnt = cntCoin(grid, i, j);
                max = Math.max(max, cnt);
            }
        }

        System.out.println(max);
    }

    public static int cntCoin(int[][] grid, int x, int y){
        
        int dx[] = {0, -1, -1, -1, 0, 0, 1, 1, 1};
        int dy[] = {0, -1, 0, 1, -1, 1, -1, 0, 1};

        int coin = 0;

        for(int i=0; i<9; i++){
            int nextX = dx[i] + x;
            int nextY = dy[i] + y;
            if(grid[nextX][nextY] == 1) coin++;
        }

        return coin;
    }
}