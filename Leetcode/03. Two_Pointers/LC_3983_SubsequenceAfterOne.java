public class LC_3983_SubsequenceAfterOne {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length(), n = t.length();
        if (m > n + 1) return false;      // quick prune (m > n is not always false-checked below)
        final int INF = Integer.MAX_VALUE;

        // pre[k]: chars of t consumed to match s[0..k-1] greedily from the left
        int[] pre = new int[m + 1];
        java.util.Arrays.fill(pre, INF);
        pre[0] = 0;
        int p = 0;
        for (int k = 0; k < m; k++) {
            while (p < n && t.charAt(p) != s.charAt(k)) p++;
            if (p == n) break;            // rest stay INF
            p++;
            pre[k + 1] = p;
        }
        if (pre[m] != INF) return true;   // already a subsequence

        // suf[k]: latest start in t so that s[k..] is a subsequence of t[suf[k]..]
        int[] suf = new int[m + 1];
        java.util.Arrays.fill(suf, -1);
        suf[m] = n;
        int q = n - 1;
        for (int k = m - 1; k >= 0; k--) {
            while (q >= 0 && t.charAt(q) != s.charAt(k)) q--;
            if (q < 0) break;             // rest stay -1
            suf[k] = q;
            q--;
        }

        // replace s[k]: need a free slot in t between prefix and suffix
        for (int k = 0; k < m; k++) {
            if (pre[k] != INF && suf[k + 1] != -1 && pre[k] < suf[k + 1]) {
                return true;
            }
        }
        return false;
    }
}
