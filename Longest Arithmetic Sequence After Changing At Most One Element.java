class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] diff = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            diff[i] = nums[i + 1] - nums[i];
        }

        // left[i]: length of arithmetic subarray ending at index i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            left[i] = (diff[i - 1] == diff[i - 2]) ? left[i - 1] + 1 : 2;
        }

        // right[i]: length of arithmetic subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            right[i] = (diff[i] == diff[i + 1]) ? right[i + 1] + 1 : 2;
        }

        int ans = 3; // With n >= 3, we can always make at least length 3
        for (int i = 0; i < n; i++) {
            // Case 1: Extend an existing subarray by changing 1 neighbor
            ans = Math.max(ans, Math.min(n, left[i] + 1));
            ans = Math.max(ans, Math.min(n, right[i] + 1));

            // Case 2: Change nums[i] to bridge nums[i - 1] and nums[i + 1]
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int d = gap / 2;
                    int l = (i >= 2 && diff[i - 2] == d) ? left[i - 1] : 1;
                    int r = (i + 1 < n - 1 && diff[i + 1] == d) ? right[i + 1] : 1;
                    ans = Math.max(ans, l + 1 + r);
                }
            }
        }

        return ans;
    }
}
