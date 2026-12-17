import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SWEA24524 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            int N = Integer.parseInt(br.readLine().trim());
            int[] checkPoints = new int[N];

            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            for (int i = 0; i < N; i++) {
                checkPoints[i] = Integer.parseInt(st.nextToken());
            }

            int totalDistance = 0;
            for (int i = 1; i < N; i++) {
                totalDistance += Math.abs(checkPoints[i] - checkPoints[i - 1]);
            }

            int minDistance = totalDistance;

            // 0번과 N - 1번은 시점 종점이라 필수. 따라서 1 ~ N - 2번을 하나씩 건너뛰면서 체크
            for (int i = 1; i <= N - 2; i++) {
                int removeDistance = Math.abs(checkPoints[i] - checkPoints[i - 1]) + Math.abs(checkPoints[i + 1] - checkPoints[i]);
                int addDistance = Math.abs(checkPoints[i + 1] - checkPoints[i - 1]);

                minDistance = Math.min(minDistance, totalDistance - removeDistance + addDistance);
            }

            sb.append(minDistance).append('\n');
        }

        System.out.println(sb);
    }

}
