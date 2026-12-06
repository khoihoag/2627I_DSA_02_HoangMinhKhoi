import java.util.LinkedList;
import java.util.Stack;


public class DFS {

    public static void travesre(Graph g, int start) {
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[g.v];

        visited[start] = true;
        System.out.print(start +  " ");
        stack.push(start);

        while (!stack.isEmpty()) {
            boolean next = false;
            int top = stack.peek();

            for (int i: g.adjLists.get(top)){
                if (!visited[i]) {
                    visited[i] = true;
                    next = true;
                    System.out.print(i + " ");
                    stack.push(i);
                    break;
                }
            }

            if (!next) {
                stack.pop();
            }
        }
    }

    public static void main(String[] args) {
        Graph graph = Graph.createSampleGraph();
        travesre(graph, 0);
    }
}
