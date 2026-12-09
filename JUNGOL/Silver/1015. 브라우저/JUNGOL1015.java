import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class JUNGOL1015 {

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        Deque<String> forwardStack = new ArrayDeque<>();
        Deque<String> backwardStack = new ArrayDeque<>();
        String currentPage = "http://www.acm.org/";

        String commandLine;
        while ((commandLine = br.readLine()) != null) {
            commandLine = commandLine.trim();
            if (commandLine.isEmpty()) { // 문제에 따라 사용하지 않음.
                continue;
            }
            if ("QUIT".equals(commandLine)) {
                break;
            }

            StringTokenizer st = new StringTokenizer(commandLine);
            String command = st.nextToken();

            if ("BACK".equals(command)) {
                if (backwardStack.isEmpty()) {
                    sb.append("Ignored\n");
                } else {
                    forwardStack.push(currentPage);
                    currentPage = backwardStack.pop();
                    sb.append(currentPage).append('\n');
                }
            } else if ("FORWARD".equals(command)) {
                if (forwardStack.isEmpty()) {
                    sb.append("Ignored\n");
                } else {
                    backwardStack.push(currentPage);
                    currentPage = forwardStack.pop();
                    sb.append(currentPage).append('\n');
                }
            } else if ("VISIT".equals(command)) {
                if (!st.hasMoreTokens()) { // 문제에 따라 사용하지 않음.
                    sb.append("Ignored\n");
                    continue;
                }
                backwardStack.push(currentPage);
                currentPage = st.nextToken();
                forwardStack.clear();
                sb.append(currentPage).append('\n');
            }
        }

        System.out.print(sb);
    }

}
