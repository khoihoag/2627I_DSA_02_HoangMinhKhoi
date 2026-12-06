import java.util.LinkedList;
import java.util.Queue;

public class BFS {
    public static void traverse(Graph g , int start) {
        boolean[] visited = new boolean[g.v];
        Queue<Integer> queue = new LinkedList<>();

        queue.add(start);
        visited[start] = true;

        while(!queue.isEmpty()) {
            int v = queue.poll();
            System.out.print(v + " ");
            for (int i: g.adjLists.get(v)) {
                if(!visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
    }
    public static void main(String[] args) {
        Graph g = Graph.createSampleGraph();
        traverse(g, 0);
    }
}
