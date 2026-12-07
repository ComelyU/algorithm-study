import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SWEA24001 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String command = br.readLine().trim();

            int maxDistance = Math.max(getMaxDistance(command, 'L'), getMaxDistance(command, 'R'));

            sb.append(maxDistance).append('\n');
        }

        System.out.print(sb);
    }

    private static int getMaxDistance(String command, char repalceChar) {
        int position = 0;
        int maxDistance = 0;

        for (char cmd : command.toCharArray()) {
            if (cmd == '?') {
                cmd = repalceChar;
            }

            if (cmd == 'L') {
                position--;
            } else if (cmd == 'R') {
                position++;
            }

            maxDistance = Math.max(maxDistance, Math.abs(position));
        }

        return maxDistance;
    }

}
