import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class JUNGOL1860 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        long[] scores = new long[N];
        for (int i = 0; i < N; i++) {
            scores[i] = Long.parseLong(br.readLine().replace(".", ""));
        }
        Arrays.sort(scores);

        long trimmedSum = 0;
        for (int i = K; i < N - K; i++) {
            trimmedSum += scores[i];
        }

        long adjustedSum = trimmedSum + (scores[K] * K) + (scores[N - K - 1] * K);

        System.out.println(sumToAverage(trimmedSum, N - 2 * K));
        System.out.println(sumToAverage(adjustedSum, N));

        // double로 풀이 시에는 1e-8을 더해 보정.
    }

    private static String sumToAverage(long totalScore, int count) {
        long scaled = (totalScore * 100) / count;

        long rounded = (scaled + 5) / 10;

        long integerPart = rounded / 100;
        long decimalPart = rounded % 100;

        return String.format("%d.%02d", integerPart, decimalPart);
    }

}
