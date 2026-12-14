class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int n = g.length;
        int m = s.length;
        Arrays.sort(g);
        Arrays.sort(s);
        int j=n-1;
        int c=0;
        for(int i=m-1;i>=0;i--){
            while(j>=0 && g[j]>s[i]){
                j--;
            }
            if(j>=0){
            c++;
            j--;
            }
        }
        return c;
    }
}