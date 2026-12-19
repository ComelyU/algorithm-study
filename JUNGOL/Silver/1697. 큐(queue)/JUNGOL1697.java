import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.StringTokenizer;

public class JUNGOL1697 {

//    // ArrayDeque
//    public static void main(String[] args) throws Exception {
//        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//        StringBuilder sb = new StringBuilder();
//
//        int N = Integer.parseInt(br.readLine().trim());
//        Queue<Integer> queue = new ArrayDeque<>();
//
//        for (int i = 0; i < N; i++) {
//            StringTokenizer st = new StringTokenizer(br.readLine().trim());
//            String cmd = st.nextToken();
//
//            switch (cmd) {
//                case "i":
//                    int num = Integer.parseInt(st.nextToken());
//                    queue.offer(num);
//                    break;
//                case "o":
//                    if (queue.isEmpty()) {
//                        sb.append("empty\n");
//                    } else {
//                        sb.append(queue.poll()).append('\n');
//                    }
//                    break;
//                case "c":
//                    sb.append(queue.size()).append('\n');
//                    break;
//            }
//        }
//
//        System.out.print(sb);
//    }

    // Array + Two Pointer
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine().trim());

        int[] queue = new int[N];
        int front = 0, rear = 0;

        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine().trim());
            String cmd = st.nextToken();

            switch (cmd) {
                case "i":
                    int num = Integer.parseInt(st.nextToken());
                    queue[rear++] = num;
                    break;
                case "o":
                    if (front == rear) {
                        sb.append("empty\n");
                    } else {
                        sb.append(queue[front++]).append('\n');
                    }
                    break;
                case "c":
                    sb.append(rear - front).append('\n');
                    break;
            }
        }

        System.out.print(sb);
    }


}
