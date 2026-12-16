import java.util.Arrays;

public class PGM12938 {

    public int[] solution(int n, int s) {
        if (n > s) {
            return new int[]{-1};
        }

        int[] set = new int[n];
        int quotient = s / n;
        int remainder = s % n;

        Arrays.fill(set, quotient);
        for (int i = n - remainder; i < n; i++) {
            set[i]++;
        }

        return set;
    }

}
