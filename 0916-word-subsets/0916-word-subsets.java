class Solution {
    public List<String> wordSubsets(String[] words1, String[] words2) {
        int[] maxFreq = new int[26];
        
        for (String b : words2) {
            int[] currentFreq = countFrequencies(b);
            for (int i = 0; i < 26; i++) {
                maxFreq[i] = Math.max(maxFreq[i], currentFreq[i]);
            }
        }
        
        List<String> result = new ArrayList<>();
        for (String a : words1) {
            int[] currentFreq = countFrequencies(a);
            if (isUniversal(currentFreq, maxFreq)) {
                result.add(a);
            }
        }
        
        return result;
    }
    
    private int[] countFrequencies(String word) {
        int[] freq = new int[26];
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }
        return freq;
    }
    
    private boolean isUniversal(int[] wordFreq, int[] maxFreq) {
        for (int i = 0; i < 26; i++) {
            if (wordFreq[i] < maxFreq[i]) {
                return false;
            }
        }
        return true;
    }
}