
class Solution {

    int count = 0;
    int totalCells = 0;

    public int uniquePathsIII(int[][] grid) {
        int startRow = 0, startCol = 0;

        int m = grid.length;
        int n = grid[0].length;

        // Count all non-obstacle cells and find start
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] != -1) {
                    totalCells++;
                }

                if (grid[i][j] == 1) {
                    startRow = i;
                    startCol = j;
                }
            }
        }

        dfs(grid, startRow, startCol, 0);

        return count;
    }

    private void dfs(int[][] grid, int row, int col, int visited) {

        // Reached destination
        if (grid[row][col] == 2) {
            if (visited + 1 == totalCells) {
                count++;
            }
            return;
        }

        // Mark current cell as visited
        int temp = grid[row][col];
        grid[row][col] = -1;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int k = 0; k < 4; k++) {
            int nr = row + dr[k];
            int nc = col + dc[k];

            if (nr >= 0 && nr < grid.length &&
                nc >= 0 && nc < grid[0].length &&
                grid[nr][nc] != -1) {

                dfs(grid, nr, nc, visited + 1);
            }
        }

        // Backtrack: restore original cell
        grid[row][col] = temp;
    }
}
