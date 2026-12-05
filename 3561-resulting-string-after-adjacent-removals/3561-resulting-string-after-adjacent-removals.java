
import java.util.*;

class Solution {
    public String resultingString(String s) {

        Deque<Integer> st = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);

            if (st.isEmpty()) {
                st.push((int) current);
            } else {
                char top = (char) (int) st.peek();

                if (isConsecutive(top, current)) {
                    st.pop();
                } else {
                    st.push((int) current);
                }
            }
        }

        StringBuilder result = new StringBuilder();

        while (!st.isEmpty()) {
            result.append((char) (int) st.removeLast());
        }

        return result.toString();
    }

    boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 || Math.abs(a - b) == 25;
    }
}
