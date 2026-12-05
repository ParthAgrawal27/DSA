class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for(char c : s.toCharArray()){

            if(st.length() > 0){
                char top = st.charAt(st.length() - 1 );

                if(Math.abs(c - top) == 1 || Math.abs(c - top ) == 25){
                    st.deleteCharAt(st.length() - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}