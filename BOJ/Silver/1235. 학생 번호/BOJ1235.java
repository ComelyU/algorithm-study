import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

public class BOJ1235 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine().trim());

        String[] studentNumbers = new String[N];
        for (int i = 0; i < N; i++) {
            studentNumbers[i] = br.readLine().trim();
        }

        int len = studentNumbers[0].length();

        for (int k = 1; k <= len; k++) {
            Set<String> hashSet = new HashSet<>();

            for (int i = 0; i < N; i++) {
                hashSet.add(studentNumbers[i].substring(len - k));
            }

            if (hashSet.size() == N) {
                System.out.println(k);
                break;
            }
        }
    }

}
