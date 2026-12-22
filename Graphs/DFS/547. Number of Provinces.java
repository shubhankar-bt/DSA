// Recovered from your Java code shared in our practice chat. Formatting normalized; algorithm unchanged.
class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        boolean[] vis = new boolean[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                count++;
                dfs(i, isConnected, vis);
            }
        }
        return count;
    }
    private void dfs(int current, int[][] isConnected, boolean[] vis) {
        vis[current] = true;
        for (int j = 0; j < isConnected.length; j++) {
            if (!vis[j] && isConnected[current][j] == 1) {
                dfs(j, isConnected, vis);
            }
        }
    }
}
