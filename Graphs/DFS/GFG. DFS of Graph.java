// Recovered from your Java code shared in our practice chat. Formatting normalized; algorithm unchanged.
import java.util.*;

class Solution {
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        ArrayList<Integer> result = new ArrayList<>();
        boolean[] vis = new boolean[adj.size()];
        vis[0] = true;
        solve(0, adj, vis, result);
        return result;
    }
    private void solve(int current, ArrayList<ArrayList<Integer>> adj,
                       boolean[] vis, ArrayList<Integer> result) {
        vis[current] = true;
        result.add(current);
        for (int i : adj.get(current)) {
            if (!vis[i]) {
                solve(i, adj, vis, result);
            }
        }
    }
}
