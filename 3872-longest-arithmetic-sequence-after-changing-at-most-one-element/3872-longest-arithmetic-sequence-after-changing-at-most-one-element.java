class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 3) {
            return n;
        }

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        int ans = 3;
        for (int i = 2; i < n; i++) {
            if ((long) nums[i] - nums[i - 1] == (long) nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
                ans = Math.max(ans, left[i]);
            }
        }
        for (int i = n - 3; i >= 0; i--) {
            if ((long) nums[i + 1] - nums[i] == (long) nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
                ans = Math.max(ans, right[i]);
            }
        }
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i + 1 < n) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            if (i > 0 && i + 1 < n) {
                long diff = (long) nums[i + 1] - nums[i - 1];
                if (diff % 2 == 0) {
                    long d = diff / 2;
                    int len = 3;
                    if (i - 2 >= 0 && (long) nums[i - 1] - nums[i - 2] == d) {
                        len += left[i - 1] - 1;
                    }
                    if (i + 2 < n && (long) nums[i + 2] - nums[i + 1] == d) {
                        len += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, len);
                }
            }
        }

        return ans;
    }
}