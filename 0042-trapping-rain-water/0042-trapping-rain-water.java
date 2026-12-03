class Solution {
    public int trap(int[] height) {
        //as we traverse form left we can compute leftmax for an ele at any index>>>>> but how we could know the right max for that index....?????

        // for this problem we need to precompute the right max arr in before hand for each index with the same logic of how we compute left max

        int[] right_max = new int[height.length];
        int rmax=Integer.MIN_VALUE;
        for(int i=height.length-1;i>=0;i--){
            if(height[i]>rmax){
                rmax=height[i];
            }
            right_max[i]=rmax;
        }
        int lmax=Integer.MIN_VALUE;
        int area=0;
        for(int i=0;i<height.length;i++){
            lmax=Math.max(lmax,height[i]);
             area+= Math.abs(Math.min(right_max[i],lmax)-height[i]);
        }
        return area;
    }
}