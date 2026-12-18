class Solution {
    public int[][] rotateGrid(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        for (int l = 0; l < Math.min(m, n) / 2; l++) {
            int minr = l, maxr = m - 1 - l;
            int minc = l, maxc = n - 1 - l;

            int te = 2 * (maxr - minr + maxc - minc);

            for (int i = 0; i < k % te; i++) {
                fn(grid, minr, maxr, minc, maxc);
            }
        }
        return grid;
    }

    public void fn(int[][] grid, int minr, int maxr, int minc, int maxc) {
        int temp = grid[minr][minc];

        for (int i = minc; i < maxc; i++) {
            grid[minr][i] = grid[minr][i + 1];
        }

        for (int i = minr; i < maxr; i++) {
            grid[i][maxc] = grid[i + 1][maxc];
        }

        for (int i = maxc; i > minc; i--) {
            grid[maxr][i] = grid[maxr][i - 1];
        }

        for (int i = maxr; i > minr + 1; i--) {
            grid[i][minc] = grid[i - 1][minc];
        }

        grid[minr + 1][minc] = temp;
    }
}