class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n = nums.length , left = 0 , right = 0;
        for(int i=0;i<k;i++){
            left += nums[i];
            right += nums[n-i-1];
        }
        return Math.abs(left-right);
    }
}