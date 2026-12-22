import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class SWEA25330 {

    private static final int DIGIT_COUNT = 10;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String str = br.readLine().trim();

            if (isDistanceString(str)) {
                sb.append("yes\n");
            } else {
                sb.append("no\n");
            }
        }

        System.out.print(sb);
    }

    private static boolean isDistanceString(String str) {
        int length = str.length();

        if (length % 2 != 0) {
            return false;
        }

        int[] counts = new int[DIGIT_COUNT];
        int[] firstIndexes = new int[DIGIT_COUNT];
        Arrays.fill(firstIndexes, -1);

        for (int i = 0; i < length; i++) {
            int num = str.charAt(i) - '0';
            counts[num]++;

            if (counts[num] == 1) {
                firstIndexes[num] = i;
            } else if (counts[num] == 2) {
                if (i - firstIndexes[num] - 1 != num) {
                    return false;
                }
            } else {
                return false;
            }
        }

        for (int count : counts) {
            if (count == 1) {
                return false;
            }
        }

        return true;
    }

}
