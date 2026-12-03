import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1011 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());
            long dis = y - x;

            /*
                dis = 1 : 1 (1)
                dis = 2 : 1 1 (2)
                dis = 3 : 1 1 1 (3)
                dis = 4 : 1 2 1 (3)
                dis = 5 : 1 2 1 1 (4)
                dis = 6 : 1 2 2 1 (4)
                dis = 7 : 1 2 2 1 1 (5)
                dis = 8 : 1 2 2 2 1 (5)
                dis = 9 : 1 2 3 2 1 (5)
                dis = 10 : 1 2 3 2 1 1 (6)
                dis = 11 : 1 2 3 2 2 1 (6)
                dis = 12 : 1 2 3 3 2 1 (6)
                dis = 13 : 1 2 3 2 2 2 1 (7)
                dis와 양의 제곱근의 정수 부분에 따라 이동 횟수가 3가지 경우로 나뉨. (양의 제곱근의 정수 부분을 isqrt라 함)
                dis = isqrt ^ 2: 2 * isqrt - 1
                isqrt ^ 2 < dis <= isqrt ^ 2 + isqrt: 2 * isqrt
                dis > isqrt ^ 2 + isqrt: 2 * isqrt + 1
            */

            long isqrt = (long) Math.sqrt(dis);

            if (isqrt == Math.sqrt(dis)) {
                sb.append(isqrt * 2 - 1).append('\n');
            } else if (dis <= isqrt * isqrt + isqrt) {
                sb.append(isqrt * 2).append('\n');
            } else {
                sb.append(isqrt * 2 + 1).append('\n');
            }
        }

        System.out.print(sb);
    }

}
