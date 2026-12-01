class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
       int[] arr = new int[m];
       for(int i=0;i<m;i++){
        arr[i]=nums1[i];
       } 
       int p=0,q=0;
       //arr --> p
       //nums2 ---> q
       int ind=0;
       while(p<arr.length && q<nums2.length){
        if(arr[p]<=nums2[q]){
            nums1[ind++]=arr[p];
            p++;
        }
        else{
            nums1[ind++]=nums2[q];
            q++;
        }
       }
       while(p<arr.length){
        nums1[ind++]=arr[p];
            p++;
       }
       while(q<nums2.length){
        nums1[ind++]=nums2[q];
            q++;
       }
    }
}