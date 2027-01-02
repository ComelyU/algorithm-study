import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BOJ1284 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String N = br.readLine();

            if (N == null || N.equals("0")) {
                break;
            }

            int length = 1;

            for (int i = 0; i < N.length(); i++) {
                char num = N.charAt(i);

                // 각 숫자가 차지하는 너비에 앞 숫자와의 사이 여백 1 가산
                if (num == '1') {
                    length += 3;
                } else if (num == '0') {
                    length += 5;
                } else {
                    length += 4;
                }
            }

            sb.append(length).append('\n');
        }

        System.out.println(sb);
    }

}
