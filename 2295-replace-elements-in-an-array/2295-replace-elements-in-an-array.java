class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        int x,y;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        int in;
        for(int i=0;i<m;i++){
            x=operations[i][0];
            y=operations[i][1];
            if(map.containsKey(x)){
                in = map.get(x);
                nums[in]=y; 
                map.put(y, in);
                map.remove(x);

            }
        }
        return nums;
    }
}