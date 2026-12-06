class Solution {
    public int minOperations(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int x : nums){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int ans = 0;
        for(Integer key : map.keySet()){
            int size = map.get(key);
            if(size==1) return -1;
            ans += (size/3)+(size%3==0?0:1);
        }
        return ans;
    }
}