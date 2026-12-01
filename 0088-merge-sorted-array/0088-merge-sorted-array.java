class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // for these kind of problems we need to fill from ending so that we dont miss any ele in the middle of process

        int i=m-1,j=n-1;
        int ind=nums1.length-1;
    while(i>=0 && j>=0){
        if(nums1[i]>=nums2[j]){
            nums1[ind--]=nums1[i];
            i--;
        }
        else{
            nums1[ind--]=nums2[j];
            j--;
        }
    }
    while(i>=0){
        nums1[ind--]=nums1[i];
        i--;
    }
    while(j>=0){
        nums1[ind--]=nums2[j];
        j--;
    }


       
    }
}