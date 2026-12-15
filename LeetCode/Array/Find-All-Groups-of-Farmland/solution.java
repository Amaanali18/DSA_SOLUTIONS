
class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(land[i][j] == 1) {
                    if((i > 0 && land[i-1][j] == 1) ||
                       (j > 0 && land[i][j-1] == 1))
                        continue;
                    int x = i, y = j;
                    while(x < n-1 && land[x+1][j] == 1) x++;
                    while(y < m-1 && land[i][y+1] == 1) y++;
                    ans.add(new int[]{i, j, x, y});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}