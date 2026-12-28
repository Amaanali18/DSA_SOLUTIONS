class Solution {
    public int firstDayBeenInAllRooms(int[] nextVisit) {
        int n = nextVisit.length , mod = 1_000_000_007;
        long[] dp = new long[n];
        dp[0] = 0;
        for(int i=0;i<n-1;i++){
            if(i==nextVisit[i]){
                dp[i+1] = (dp[i]+2)%mod;
            }else{
                dp[i+1] = (2*dp[i]-dp[nextVisit[i]]+2)%mod;
                dp[i+1] = (dp[i+1]+mod)%mod;
            }
        }
        return (int)dp[n-1];
    }
}