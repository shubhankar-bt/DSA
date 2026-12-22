// Recovered from your Java code shared in our practice chat. Formatting normalized; algorithm unchanged.
import java.util.*;

class Solution {
    public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj) {
        Queue<Integer> q = new LinkedList<>();
        ArrayList<Integer> result = new ArrayList<>();
        boolean vis[] = new boolean[adj.size()];
        q.add(0);
        vis[0] = true;
        while (!q.isEmpty()) {
            int current = q.poll();
            result.add(current);
            for (int neighbour : adj.get(current)) {
                if (vis[neighbour] == false) {
                    q.add(neighbour);
                    vis[neighbour] = true;
                }
            }
        }
        return result;
    }
}
