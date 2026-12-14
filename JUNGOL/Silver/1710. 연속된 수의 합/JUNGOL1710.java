import java.io.BufferedReader;
import java.io.InputStreamReader;

public class JUNGOL1710 {

    // 수학적 풀이
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        // 연속된 k개의 자연수 합이 N인 시작 숫자 x에 대해 다음 식이 성립
        // N = x + (x + 1) + ... + (x + k - 2) + (x + k - 1) = kx + k(k - 1) / 2
        // 따라서 N에 1 + 2 + ... + (k - 1) = k(k - 1) / 2를 뺀 값이 k로 나누어 떨어지면 됨

        int count = 0;
        int k = 1; // 연속된 수의 개수

        while (true) {
            int offsetSum = k * (k - 1) / 2;

            if (N - offsetSum <= 0) {
                break;
            }

            if ((N - offsetSum) % k == 0) {
                count++;
            }

            k++;
        }

        System.out.println(count);
    }


//    // 투 포인터
//    public static void main(String[] args) throws Exception {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//        int N = Integer.parseInt(br.readLine());
//
//        int start = 1, end = 1, sum = 1, count = 0;
//
//        while (start <= N) {
//            if (sum == N) {
//                count++;
//                sum -= start;
//                start++;
//            } else if (sum < N) {
//                end++;
//                sum += end;
//            } else {
//                sum -= start;
//                start++;
//            }
//        }
//
//        System.out.println(count);
//    }

}
