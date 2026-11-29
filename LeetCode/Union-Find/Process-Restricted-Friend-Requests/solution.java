class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        size = new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
        int size = requests.length;
        boolean[] ans = new boolean[size];
        for(int i=0;i<size;i++){
            int u = find(requests[i][0]);
            int v = find(requests[i][1]);
            if(u==v){
                ans[i]=true;
                continue;
            }
            boolean valid = true;
            for(int[] row : restrictions){
                int x = find(row[0]);
                int y = find(row[1]);
                if((x==u && y==v) || (x==v && y==u)){
                    valid = false;
                    break;
                }
            }
            if(valid){
                ans[i] = true;
                union(u,v);
            }else{
                ans[i] = false;
            }
        }
        return ans;
    }
    public int[] parent;
    public int[] size;
    public int find(int x){
        if(parent[x]!=x) return find(parent[x]);
        return parent[x];
    }
    public void union(int x,int y){
        int u = find(x) , v = find(y);
        if(u==v){
            return;
        }
        if(size[u]>size[v]){
            parent[v]=u;
            size[u]+=size[v];
        }else{
            parent[u]=v;
            size[v]+=size[u];
        }
    }
}