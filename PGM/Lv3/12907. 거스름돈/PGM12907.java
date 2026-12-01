public class PGM12907 {

    public int solution(int n, int[] money) {
        final int MOD = 1_000_000_007;

        int[] dp = new int[n + 1];
        dp[0] = 1; // 0원을 만드는 방법은 1가지

        // 화폐 단위를 하나씩 추가하며 dp 계산. 경우의 수 누적.
        for (int coin : money) {
            for (int i = coin; i <= n; i++) {
                dp[i] = (dp[i] + dp[i - coin]) % MOD;
            }
        }

        return dp[n];
    }

}
