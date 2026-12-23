class Solution {
    public long appealSum(String s) {
        int[] lastseen = new int[26];
        Arrays.fill(lastseen , -1);
        long sum = 0 , ans = 0;
        for(int i=0;i<s.length();i++){
            int j = s.charAt(i)-'a';
            sum += (i-lastseen[j]);
            ans += sum;
            lastseen[j]=i;
        }
        return ans;
    }
}