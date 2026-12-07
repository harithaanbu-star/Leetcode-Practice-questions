class Solution {
    public int trap(int[] height) {
        int n= height.length;
        int[] suff = new int[n];
        int [] pref = new int[n];
        pref[0]=height[0];
        suff[n-1]=height[n-1];
        for(int i=1;i<n;i++){
            pref[i]=Math.max(pref[i-1],height[i]);
            
        }
        for(int i=n-2;i>=0;i--){
            suff[i]= Math.max(suff[i+1],height[i]);
        }
        int wat =0;
        for(int i=0;i<n;i++){
            wat+=Math.min(suff[i],pref[i])-height[i];
        }
        return wat;
    }
}