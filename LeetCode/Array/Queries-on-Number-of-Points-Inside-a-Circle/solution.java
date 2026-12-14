class Solution {
    public int[] countPoints(int[][] points, int[][] queries) {
        int n = queries.length;
        int[] ans = new int[n];
        for(int i=0;i<n;i++){
            int x = queries[i][0];
            int y = queries[i][1];
            int r = queries[i][2];
            int count = 0;
            for(int[] row : points){
                if(dothemath(x,y,row[0],row[1],r)) count++;
            }
            ans[i] = count;
        }
        return ans;
    }
    public boolean dothemath(int a,int b,int c,int d,int e){
        double left = Math.pow(a-c,2);
        double right = Math.pow(d-b,2);
        double mid = Math.sqrt(left + right);
        return mid<=e;
    }
}