class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long sum = 0 , temp = 0;
        for(int x : nums) sum+=x;
        long ans = Long.MAX_VALUE;
        int idx = -1;
        for(int i=0;i<n;i++){
            temp += nums[i];
            sum -= nums[i];
            long left = temp / (i+1);
            long right = 0;
            if(i!=n-1) right=sum/(n-i-1);
            long diff = Math.abs(left-right);
            if(diff<ans){
                ans = diff;
                idx = i;
            }
        }
        return idx;
    }
}