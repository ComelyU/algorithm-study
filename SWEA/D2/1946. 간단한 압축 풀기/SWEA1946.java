import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class SWEA1946 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        for (int tc = 1; tc <= T; tc++) {
            sb.append('#').append(tc).append('\n');

            int N = Integer.parseInt(br.readLine().trim());
            int count = 0;

            for (int i = 0; i < N; i++) {
                StringTokenizer st = new StringTokenizer(br.readLine().trim());
                String alphabet = st.nextToken();
                int repeatCount = Integer.parseInt(st.nextToken());

                for (int j = 0; j < repeatCount; j++) {
                    sb.append(alphabet);
                    count++;

                    if (count == 10) {
                        sb.append('\n');
                        count = 0;
                    }
                }
            }

            if (count != 0) {
                sb.append('\n');
            }
        }

        System.out.print(sb);
    }

}
