import java.util.Stack;

public class LC_3561_ResultingAfterRemovals {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++){
            if (!sb.isEmpty() && (Math.abs(s.charAt(i) - sb.charAt(sb.length() - 1)) == 1 || Math.abs(s.charAt(i) - sb.charAt(sb.length() - 1)) == 25)){
                sb.delete(sb.length() -1, sb.length());
            } else {
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}
