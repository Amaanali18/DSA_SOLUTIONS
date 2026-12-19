class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder str = new StringBuilder();
        for(String word : words){
            if(str.append(word).toString().equals(s)) return true;
        }
        return false;
    }
}