class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder res = new StringBuilder();
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (!st.empty() && st.peek() == ch[i]) {
                st.pop();
            } else {
                st.push(ch[i]);
            }
        }
        while (!st.empty()) {
            res.append(st.peek());
            st.pop();
        }
        return res.reverse().toString();
    }
}