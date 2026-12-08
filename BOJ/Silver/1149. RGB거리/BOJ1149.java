import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1149 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine().trim());
        int[][] dp = new int[3][N + 1]; // row = 0: RED, 1: GREEN, 2: BLUE

        for (int i = 1; i <= N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            int redCost = Integer.parseInt(st.nextToken());
            int greenCost = Integer.parseInt(st.nextToken());
            int blueCost = Integer.parseInt(st.nextToken());

            int houseIdx = i;
            int prevHouseIdx = i - 1;

            dp[0][houseIdx] = Math.min(dp[1][prevHouseIdx], dp[2][prevHouseIdx]) + redCost;
            dp[1][houseIdx] = Math.min(dp[0][prevHouseIdx], dp[2][prevHouseIdx]) + greenCost;
            dp[2][houseIdx] = Math.min(dp[0][prevHouseIdx], dp[1][prevHouseIdx]) + blueCost;
        }

        System.out.println(Math.min(dp[0][N], Math.min(dp[1][N], dp[2][N])));
    }

}
