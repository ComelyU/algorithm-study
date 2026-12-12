import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SWEA1945 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        final int[] bases = {2, 3, 5, 7, 11};

        int T = Integer.parseInt(br.readLine().trim());
        for (int tc = 1; tc <= T; tc++) {
            int N = Integer.parseInt(br.readLine().trim());

            sb.append('#').append(tc);
            for (int base : bases) {
                int exponent = 0;
                while (N % base == 0) {
                    exponent++;
                    N /= base;
                }
                sb.append(' ').append(exponent);
            }
            sb.append('\n');
        }

        System.out.print(sb);
    }

}
