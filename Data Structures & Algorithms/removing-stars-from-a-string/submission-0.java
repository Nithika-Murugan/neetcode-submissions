class Solution {
    public String removeStars(String tokens) {
        Stack<Character> st=new Stack<>();
        for(char s: tokens.toCharArray()){
            if(s=='*'){
                st.pop();
            }else{
                st.push(s);
            }
        }
        StringBuilder sb=new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}