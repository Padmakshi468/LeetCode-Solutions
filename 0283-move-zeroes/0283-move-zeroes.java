class Solution {
    public void moveZeroes(int[] nums) {
        int zeroind=0;
       
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                //swap the num with zeroind
                int temp=nums[zeroind];
                nums[zeroind++]=nums[i];
                nums[i]=temp;
            }
        }
    }
}