import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BOJ1145 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int[] nums = new int[5];
        
        StringTokenizer st = new StringTokenizer(br.readLine().trim());
        for (int i = 0; i < 5; i++) {
            nums[i] = Integer.parseInt(st.nextToken());
        }
        
        int minLCM = Integer.MAX_VALUE;

        // 5개 중 3개를 고르는 모든 조합 (5C3 = 10가지)
        for (int i = 0; i < 3; i++) {
            for (int j = i + 1; j < 4; j++) {
                for (int k = j + 1; k < 5; k++) {
                    int ijLCM = getLCM(nums[i], nums[j]);
                    int ijkLCM = getLCM(ijLCM, nums[k]);

                    minLCM = Math.min(minLCM, ijkLCM);
                }
            }
        }

        System.out.println(minLCM);
    }

    // 최소공배수 구하기
    private static int getLCM(int a, int b) {
        return (a / getGCD(a, b)) * b; // (a * b) / getGCD(a, b)
    }

    // 최대공약수 구하기 (유클리드 호제법)
    private static int getGCD(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }

        return a;
    }

}
