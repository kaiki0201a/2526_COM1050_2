import java.sql.SQLOutput;

public class LC_1961_Check_If_IsaPrefixArray {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        int m = 0;
        for (String st: words){
            m += st.length();
            sb.append(st);

            if (m == n){
                if (s.compareTo(sb.toString()) == 0) return true;
            }
            if (m > n) return false;
        }

        return false;
    }
}
