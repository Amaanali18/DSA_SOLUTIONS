class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int sum = 0 , ans = Integer.MAX_VALUE , left = 0 , right = 0 , n = nums.length;
        if(n==0) return 0;
        while(right<n){
            sum += nums[right++];
            while(sum >= target){
                ans = Math.min(ans , right-left);
                sum -= nums[left++];
            }
        }
        return ans==Integer.MAX_VALUE?0:ans;
    }
}