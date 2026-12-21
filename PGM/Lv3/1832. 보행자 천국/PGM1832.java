public class PGM1832 {

    int MOD = 20170805;

    public int solution(int m, int n, int[][] cityMap) {
        // dp[r][c][dir]
        // dir = 0: 위에서 아래로 진입하는 경우의 수
        // dir = 1: 왼쪽에서 오른쪽으로 진입하는 경우의 수
        int[][][] dp = new int[m + 1][n + 1][2];

        // 출발점 초기화
        dp[1][1][0] = 1;
        dp[1][1][1] = 1;

        for (int r = 1; r <= m; r++) {
            for (int c = 1; c <= n; c++) {
                if (r == 1 && c == 1) { // 출발점 건너뛰기
                    continue;
                }

                int road = cityMap[r - 1][c - 1];

                if (road == 0) {
                    int wayCount = (dp[r - 1][c][0] + dp[r][c - 1][1]) % MOD;
                    dp[r][c][0] = wayCount;
                    dp[r][c][1] = wayCount;
                } else if (road == 1) {
                    dp[r][c][0] = 0;
                    dp[r][c][1] = 0;
                } else if (road == 2) {
                    dp[r][c][0] = dp[r - 1][c][0];
                    dp[r][c][1] = dp[r][c - 1][1];
                }
            }
        }

        // 도착점인 (m, n)의 cityMap 값은 항상 0
        // dir = 0, dir = 1 값이 같음
        return dp[m][n][0];
    }

}
