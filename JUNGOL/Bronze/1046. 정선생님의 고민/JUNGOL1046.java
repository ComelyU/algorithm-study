import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class JUNGOL1046 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine().trim());
        double[] scores = new double[N];

        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for (int i = 0; i < N; i++) {
            scores[i] = Double.parseDouble(st.nextToken());
        }
        Arrays.sort(scores);

        double maxAvg = (N % 2 == 0) ? 0.0 : scores[N / 2];
        for (int i = 0; i < N / 2; i++) {
            double avg = (scores[i] + scores[N - i - 1]) / 2.0;
            if (avg > maxAvg) {
                maxAvg = avg;
            }
        }

//        System.out.println(String.format("%.1f", maxAvg));
        System.out.printf("%.1f%n", maxAvg);
    }

}
