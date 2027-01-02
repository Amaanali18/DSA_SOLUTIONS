class Solution {
    public int secondHighest(String s) {
        int fmax = -1 , smax = -1;
        for(char c : s.toCharArray()){
            if(c>='0' && c<='9'){
                int x = c-'0';
                if(x > fmax){
                    smax = fmax;
                    fmax = x;
                }else if(x>smax && x!=fmax){
                    smax = x;
                }
            }
        }
        if(fmax == smax) return -1;
        return smax;
    }
}