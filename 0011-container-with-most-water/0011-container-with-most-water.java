class Solution {
    public int maxArea(int[] height) {
        // area =  min(l,h)*(h-l);
        int l=0,h=height.length-1;
        int area=0;
        while(l<h){
            int a = Math.min(height[l],height[h])*(h-l);
            area = Math.max(area,a);
            if(height[l]<height[h])
                l++;
            else
                h--;
        }
        return area;

    }
}