import java.util.*;

public class PGM132266 {

    public int[] solution(int n, int[][] roads, int[] sources, int destination) {
        List<List<Integer>> adjListGraph = new ArrayList<>(); // 인접 리스트 양방향 그래프
        for (int i = 0; i <= n; i++) {
            adjListGraph.add(new ArrayList<>());
        }
        for (int[] road : roads) {
            adjListGraph.get(road[0]).add(road[1]);
            adjListGraph.get(road[1]).add(road[0]);
        }

        int[] distances = new int[n + 1];
        Arrays.fill(distances, -1);

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(destination);
        distances[destination] = 0;

        while (!queue.isEmpty()) {
            int current = queue.poll();

            for (int next : adjListGraph.get(current)) {
                if (distances[next] == -1) {
                    distances[next] = distances[current] + 1;
                    queue.offer(next);
                }
            }
        }


        int[] answer = new int[sources.length];
        for (int i = 0; i < sources.length; i++) {
            answer[i] = distances[sources[i]];
        }

        return answer;
    }

}
