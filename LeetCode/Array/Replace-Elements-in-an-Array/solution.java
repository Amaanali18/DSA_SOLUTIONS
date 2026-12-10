class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0 ; i<nums.length ; i++){
            map.put(nums[i] , i);
        }
        for(int[] row : operations){
            if(map.containsKey(row[0])){
                map.put(row[1],map.get(row[0]));
                map.remove(row[0]);
            }
        }
        for(int key : map.keySet()){
            int idx = map.get(key);
            nums[idx] = key;
        }
        return nums;
    }
}