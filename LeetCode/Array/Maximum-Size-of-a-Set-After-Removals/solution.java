class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>() , set2 = new HashSet<>();
        for(int x : nums1) set1.add(x);
        for(int x : nums2) set2.add(x);
        int c = 0 , n = nums1.length;
        for(int x : set1) if(set2.contains(x)) c++;
        int a = set1.size() , b = set2.size();
        int c1 = a-c , c2 = b-c;
        if(c1>=(n/2) && c2>=(n/2)) return n;
        if(c1<(n/2) && c2<(n/2)) return Math.min(n,c1+c2+c);
        if(c1<(n/2)) return Math.min(n/2,c1+c) + (n/2);
        return Math.min(n/2,c2+c) + (n/2);
    }
}