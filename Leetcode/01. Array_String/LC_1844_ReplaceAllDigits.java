public class LC_1844_ReplaceAllDigits {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        int n = s.length();
        for (int i = 0; i < n; i++){
            if (i % 2 == 0)
                sb.append(s.charAt(i));
            else{
                int k =(int) s.charAt(i-1) + (int) s.charAt(i);
                System.out.println(k);
                System.out.println((char) k);
                sb.append((char) k);
            }
        }

        return sb.toString();
    }
}
