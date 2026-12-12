class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0 , max2 = 0;
        for(int i=0;i<nums.length;i++){
            int x = Math.abs(nums[i]);
            if(x>max1){
                max2 = max1;
                max1 = x;
            }else if(x>max2){
                max2 = x;
            }
        }
        return max1*max2*100_000;
    }
}