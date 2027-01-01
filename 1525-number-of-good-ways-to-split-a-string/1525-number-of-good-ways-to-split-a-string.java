class Solution {
    public int numSplits(String s) {
        int[] leftCount = new int[26];
        int[] rightCount = new int[26];
        int leftDistinct = 0;
        int rightDistinct = 0;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (rightCount[idx] == 0) {
                rightDistinct++;
            }
            rightCount[idx]++;
        }

        int goodSplits = 0;
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (leftCount[idx] == 0) {
                leftDistinct++;
            }
            leftCount[idx]++;
            rightCount[idx]--;
            if (rightCount[idx] == 0) {
                rightDistinct--;
            }
            if (leftDistinct == rightDistinct) {
                goodSplits++;
            }
        }

        return goodSplits;
    }
}
