import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BOJ1174 {

    // digit 배열의 원소 9 ~ 0까지 총 10개의 숫자를 쓰냐 안 쓰냐 총 2 ^ 10 = 1024개의 경우의 수.
    // 모두 안 쓰는 경우와 0만 쓰는 경우는 동일한 경우. => 결과적으로는 1023개의 경우의 수.
    private static final int MAX_COUNT = 1023;
    private static final int MAX_DEPTH = 10;
    private static final int UNAVAILABLE = -1;

    private static final int[] digits = {9, 8, 7, 6, 5, 4, 3, 2, 1, 0};

    private static List<Long> descNums = new ArrayList<>();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine().trim());

        if (N > MAX_COUNT) {
            System.out.println(UNAVAILABLE);
        } else {
            descNums.add(-1L); // N과 ArrayList의 index 맞추기 위한 dummy value

            dfs(0, 0);
            Collections.sort(descNums); // 오름차순 정렬

            System.out.println(descNums.get(N));
        }
    }

    private static void dfs(long descNum, int depth) {
        if (depth == MAX_DEPTH) {
            if (!descNums.contains(descNum)) {
                descNums.add(descNum);
            }

            return;
        }

        // 현재 depth의 digit 사용
        dfs(descNum * 10 + digits[depth], depth + 1);
        // 현재 depth의 digit 미사용
        dfs(descNum, depth + 1);
    }

}
