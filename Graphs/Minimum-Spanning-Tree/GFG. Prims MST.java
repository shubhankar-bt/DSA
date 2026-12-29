import java.util.ArrayList;
import java.util.PriorityQueue;

class Solution {
    record Pair(int weight, int node) {}

    // Assumes a non-empty, connected, undirected graph with int-safe total weight.
    // Each adjacency entry is [neighbour, weight].
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.weight, b.weight)
        );

        int total = 0;
        boolean[] visited = new boolean[adj.size()];
        pq.add(new Pair(0, 0));

        while (!pq.isEmpty()) {
            Pair p = pq.poll();
            int w = p.weight;
            int n = p.node;

            // A cheaper edge may have already brought n into the tree.
            if (visited[n]) continue;
            visited[n] = true;
            total += w;

            for (ArrayList<Integer> list : adj.get(n)) {
                int adjNode = list.get(0);
                int adjWeight = list.get(1);

                if (!visited[adjNode]) {
                    pq.add(new Pair(adjWeight, adjNode));
                }
            }
        }

        return total;
    }
}
