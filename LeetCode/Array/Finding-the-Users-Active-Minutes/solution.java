class Solution {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        int[] ans = new int[k];
        Map<Integer,Set<Integer>> map = new HashMap<>();
        for(int[] row : logs){
            if(map.containsKey(row[0])){
                map.get(row[0]).add(row[1]);
            }else{
                Set<Integer> set = new HashSet<>();
                set.add(row[1]);
                map.put(row[0],set);
            }
        }
        for(int key : map.keySet()){
            int idx = map.get(key).size();
            ans[idx-1]++;
        }
        return ans;
    }
}