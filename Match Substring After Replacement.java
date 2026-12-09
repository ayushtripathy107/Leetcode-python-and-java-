class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int n = s.length();
        int m = sub.length();
        
        if (m > n) {
            return false;
        }
        
        // ASCII characters range from 0 to 127
        boolean[][] canReplace = new boolean[128][128];
        
        // Every character can match itself without replacement
        for (int i = 0; i < 128; i++) {
            canReplace[i][i] = true;
        }
        
        // Record allowed one-way mappings
        for (char[] map : mappings) {
            canReplace[map[0]][map[1]] = true;
        }
        
        // Try matching 'sub' starting at each valid index 'i' in 's'
        for (int i = 0; i <= n - m; i++) {
            boolean match = true;
            for (int j = 0; j < m; j++) {
                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);
                
                if (!canReplace[subChar][sChar]) {
                    match = false;
                    break;
                }
            }
            if (match) {
                return true;
            }
        }
        
        return false;
    }
}
