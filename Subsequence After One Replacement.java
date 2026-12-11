class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        
        if (n > m) return false;
        
        // pref[i]: minimum length of prefix of t required to match s[0...i-1]
        int[] pref = new int[n + 1];
        pref[0] = 0;
        int j = 0;
        for (int i = 0; i < n; i++) {
            while (j < m && t.charAt(j) != s.charAt(i)) {
                j++;
            }
            if (j < m) {
                pref[i + 1] = j + 1;
                j++;
            } else {
                pref[i + 1] = m + 1; // Cannot match
            }
        }
        
        // Already a subsequence with 0 replacements
        if (pref[n] <= m) return true;
        
        // suff[i]: maximum starting index in t to match s[i...n-1]
        int[] suff = new int[n + 1];
        suff[n] = m;
        j = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && t.charAt(j) != s.charAt(i)) {
                j--;
            }
            if (j >= 0) {
                suff[i] = j;
                j--;
            } else {
                suff[i] = -1; // Cannot match
            }
        }
        
        // Try replacing character at index i
        for (int i = 0; i < n; i++) {
            // Check if prefix s[0..i-1] and suffix s[i+1..n-1] are valid
            // and leave at least 1 character between them in t
            if (pref[i] <= m && suff[i + 1] >= 0 && pref[i] < suff[i + 1]) {
                return true;
            }
        }
        
        return false;
    }
}
