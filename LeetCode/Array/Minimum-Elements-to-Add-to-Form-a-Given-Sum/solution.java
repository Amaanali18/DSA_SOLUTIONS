class Solution {
    public int minElements(int[] nums, int limit, int goal) {
        long sum = 0 , g = goal , l = limit;
        for(int x : nums) sum+=x;
        long ans = (Math.abs(g-sum)+l-1)/l;
        return (int)ans;
    }
}