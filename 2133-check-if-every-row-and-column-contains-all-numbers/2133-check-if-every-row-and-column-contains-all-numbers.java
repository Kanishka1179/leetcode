
class Solution {
    public boolean checkValid(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            boolean[] row = new boolean[n + 1];
            boolean[] col = new boolean[n + 1];

            for (int j = 0; j < n; j++) {
                int a = matrix[i][j];
                int b = matrix[j][i];

                if (row[a] || col[b])
                    return false;

                row[a] = true;
                col[b] = true;
            }
        }

        return true;
    }
}
