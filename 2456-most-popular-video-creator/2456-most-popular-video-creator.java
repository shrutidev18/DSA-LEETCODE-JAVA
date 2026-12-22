class Solution {
    public List<List<String>> mostPopularCreator(String[] creators, String[] ids, int[] views) {
        int n = creators.length;
        Map<String, Long> totalViews = new HashMap<>();
        Map<String, Integer> bestVideoIdx = new HashMap<>();

        long maxPopularity = 0;

        for (int i = 0; i < n; i++) {
            String creator = creators[i];
            long currentViews = views[i];

            long updatedTotal = totalViews.getOrDefault(creator, 0L) + currentViews;
            totalViews.put(creator, updatedTotal);
            maxPopularity = Math.max(maxPopularity, updatedTotal);

            if (!bestVideoIdx.containsKey(creator)) {
                bestVideoIdx.put(creator, i);
            } else {
                int prevIdx = bestVideoIdx.get(creator);
                if (views[i] > views[prevIdx] || 
                   (views[i] == views[prevIdx] && ids[i].compareTo(ids[prevIdx]) < 0)) {
                    bestVideoIdx.put(creator, i);
                }
            }
        }

        List<List<String>> result = new ArrayList<>();
        for (Map.Entry<String, Long> entry : totalViews.entrySet()) {
            if (entry.getValue() == maxPopularity) {
                String creator = entry.getKey();
                String topVideoId = ids[bestVideoIdx.get(creator)];
                result.add(Arrays.asList(creator, topVideoId));
            }
        }

        return result;
    }
}
