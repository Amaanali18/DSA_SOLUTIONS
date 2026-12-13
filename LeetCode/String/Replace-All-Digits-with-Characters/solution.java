class Solution {
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
            int x = s.charAt(i) - '0';
            char c = (char) (s.charAt(i-1) + x);
            str.setCharAt(i,c);
        }
        return str.toString();
    }
}