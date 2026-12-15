
class Solution {

    public int[][] findFarmland(int[][] land) {

        List<int[]> result = new ArrayList<>();

        int m = land.length;
        int n = land[0].length;

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (land[i][j] == 1) {

                    int r1 = i;
                    int c1 = j;

                    int r2 = i;
                    int c2 = j;

                    // Find bottom-right corner
                    while (r2 + 1 < m && land[r2 + 1][j] == 1) {
                        r2++;
                    }

                    while (c2 + 1 < n && land[i][c2 + 1] == 1) {
                        c2++;
                    }

                    // Mark farmland as visited
                    for (int r = r1; r <= r2; r++) {
                        for (int c = c1; c <= c2; c++) {
                            land[r][c] = 0;
                        }
                    }

                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}
