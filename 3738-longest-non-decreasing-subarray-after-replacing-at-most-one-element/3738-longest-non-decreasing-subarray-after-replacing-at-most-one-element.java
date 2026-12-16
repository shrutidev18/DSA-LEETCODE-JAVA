class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int[] incEnd = new int[n];
        int[] incStart = new int[n];
        java.util.Arrays.fill(incEnd, 1);
        java.util.Arrays.fill(incStart, 1);

        for (int idx = 1; idx < n; idx++) {
            if (nums[idx - 1] <= nums[idx]) {
                incEnd[idx] = incEnd[idx - 1] + 1;
            }
        }
        for (int idx = n - 2; idx >= 0; idx--) {
            if (nums[idx] <= nums[idx + 1]) {
                incStart[idx] = incStart[idx + 1] + 1;
            }
        }

        int best = 1;
        for (int idx = 0; idx < n; idx++) {
            int leftRun = idx > 0 ? incEnd[idx - 1] : 0;
            int rightRun = idx + 1 < n ? incStart[idx + 1] : 0;
            best = Math.max(best, Math.max(leftRun, rightRun) + 1);
            if (idx > 0 && idx + 1 < n && nums[idx - 1] <= nums[idx + 1]) {
                best = Math.max(best, leftRun + rightRun + 1);
            }
        }
        return best;
    }
}
