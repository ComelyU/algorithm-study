import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class JUNGOL1700 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        int[][] classes = new int[n + 1][6]; // index를 1부터 시작으로

        for (int i = 1; i <= n; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            for (int j = 1; j <= 5; j++) {
                classes[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        int maxCount = -1;
        int classLeader = -1;

        for (int i = 1; i <= n; i++) {
            int count = 0;
            for (int j = 1; j <= n; j++) {
                if (i == j) {
                    continue;
                }

                for (int grade = 1; grade <= 5; grade++) {
                    if (classes[i][grade] == classes[j][grade]) {
                        count++;
                        break; // 중복 카운팅 방지
                    }
                }
            }

            if (count > maxCount) {
                maxCount = count;
                classLeader = i;
            }
        }

        System.out.println(classLeader);
    }

}
