public class PGM12942 {

    public int solution(int[][] matrix_sizes) {
        int matrixCount = matrix_sizes.length;
        // dp[i][j]: i번째 행렬부터 j번째 행렬까지 곱하는 최소 연산 횟수
        int[][] dp = new int[matrixCount][matrixCount];

        // len: 곱할 행렬 구간의 길이 (1 ~ matrixCount - 1)
        for (int len = 1; len < matrixCount; len++) {
            for (int i = 0; i < matrixCount - len; i++) {
                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;

                int iRow = matrix_sizes[i][0];
                int jColumn = matrix_sizes[j][1];

                // k: 구간 [i, j]를 두 부분으로 나누는 기준점
                for (int k = i; k < j; k++) {
                    int cost = dp[i][k] + dp[k + 1][j] + (iRow * matrix_sizes[k][1] * jColumn);

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[0][matrixCount - 1];
    }

}
