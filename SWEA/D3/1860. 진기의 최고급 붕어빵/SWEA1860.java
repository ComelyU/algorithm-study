import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class SWEA1860 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        for (int tc = 1; tc <= T; tc++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            int N = Integer.parseInt(st.nextToken());
            int M = Integer.parseInt(st.nextToken());
            int K = Integer.parseInt(st.nextToken());

            int[] arrivalTimes = new int[N];
            st = new StringTokenizer(br.readLine().trim());

            for (int i = 0; i < N; i++) {
                arrivalTimes[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arrivalTimes);

            boolean isPossible = true;
            for (int i = 0; i < N; i++) {
                int breadCount = (arrivalTimes[i] / M) * K;

                if (breadCount < i + 1) {
                    isPossible = false;
                    break;
                }
            }

            sb.append('#').append(tc).append(' ')
                .append(isPossible ? "Possible" : "Impossible").append('\n');
        }

        System.out.print(sb);
    }

}
