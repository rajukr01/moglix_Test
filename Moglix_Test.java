
import java.util.Stack;

public class Moglix_Test {
  public static int longestValidParentheses(String str) {

    int maxLen = 0;

    Stack<Integer> st = new Stack<>();

    st.push(-1);

    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);
      if (c == '(') {
        st.push(i);
      } else {
        st.pop();
        if (st.isEmpty()) {
          st.push(i);
        } else {
          maxLen = Math.max(maxLen, i - st.peek());
        }
      }
    }
    return maxLen;
  }

  public static void main(String[] args) {
    System.out.println(longestValidParentheses("(()"));
    System.out.println(longestValidParentheses(")()())"));
    System.out.println(longestValidParentheses(""));
  }
}