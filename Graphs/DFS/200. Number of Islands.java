// Recovered from your Java code shared in our practice chat. Formatting normalized; algorithm unchanged.
class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] vis = new boolean[rows][cols];
        int count = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '1' && !vis[i][j]) {
                    count++;
                    dfs(i, j, vis, grid);
                }
            }
        }
        return count;
    }
    private void dfs(int row, int col, boolean[][] vis, char[][] grid) {
        if (row < 0 || col < 0 || row >= grid.length || col >= grid[0].length ||
            vis[row][col] == true || grid[row][col] == '0') {
            return;
        }
        vis[row][col] = true;
        dfs(row + 1, col, vis, grid);
        dfs(row - 1, col, vis, grid);
        dfs(row, col + 1, vis, grid);
        dfs(row, col - 1, vis, grid);
    }
}
