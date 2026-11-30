class Solution {
    public int removeDuplicates(int[] nums) {
        // i ---> refers to only the valid position availabe right now just if the value at "j" is valid then we just put that value at "i". 
        // we check the condition like: 2 positions back from the valid index(i) != value at j >>>> then only replace the nums[i] with nums[j] 
        int i=2,j=2;
        while(i<=j && j<nums.length){
            if(nums[i-2]==nums[j])
            j++;

            else{
                nums[i]=nums[j];
                i++;
                j++;
            }
        }
        return i;
    }
}