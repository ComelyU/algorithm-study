public class PGM12902 {

    public int solution(int n) {
        // n이 홀수: 성립 불가
        // n = 2: 3가지
        // n = 4, 6, 8, ...: 특수모양 2가지씩 추가
        // f(n) = 3f(n - 2) + 2(f(n - 4) + f(n - 6) + ... + f(0)) (단, f(0) = 1)
        // 위 식 n에 n - 2 대입 후 두 식을 빼면
        // f(n) - f(n - 2) = 3f(n - 2) - f(n -4)
        // 최종 점화식 f(n) = 4f(n - 2) - f(n - 4) (단, n >= 4, f(0) = 1, f(2) = 3)

        final int MOD = 1_000_000_007;

        if (n % 2 != 0) {
            return 0;
        }

        long[] dp = new long[n + 1];
        dp[0] = 1;
        if (n >= 2) {
            dp[2] = 3;
        }

        for (int i = 4; i <= n; i += 2) {
            // 뺄셈 연산 시 음수 가능성이 있으므로 MOD를 더한 뒤 나머지 연산
            dp[i] = (dp[i - 2] * 4 % MOD - dp[i - 4] + MOD) % MOD;
        }

        return (int) dp[n];
    }

}
