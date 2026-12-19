class Solution {
    public int minSwaps(String s) {
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c=='['){
                st.push(c);
            }else{
                if(!st.isEmpty() && st.peek()=='['){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
        }
        int size = st.size()/2;
        return (size+1)/2;
    }
}