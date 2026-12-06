
import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Stack<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        // Build directed graph
        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, x -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        // Find starting node
        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        // Iterative Hierholzer's algorithm
        List<Integer> path = new ArrayList<>();
        Stack<Integer> st = new Stack<>();

        st.push(start);

        while (!st.isEmpty()) {
            int node = st.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {
                st.push(graph.get(node).pop());
            } else {
                path.add(st.pop());
            }
        }

        Collections.reverse(path);

        // Convert path into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}
