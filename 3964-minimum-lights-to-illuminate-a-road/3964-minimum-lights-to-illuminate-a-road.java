class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left]++;
                diff[right + 1]--;
            }
        }
        int activeLights = 0;
        int addedBulbs = 0;
        int i = 0;
        int[] coverage = new int[n];
        for (int idx = 0; idx < n; idx++) {
            activeLights += diff[idx];
            coverage[idx] = activeLights;
        }

        while (i < n) {
            if (coverage[i] > 0) {
                i++;
            } else {
                addedBulbs++;
                i += 3;
            }
        }

        return addedBulbs;
    }
}
