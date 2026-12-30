class Solution {
    public int missingNumber(int[] nums) {
        int sum=0;
        int curr=0;
        for(int i=0;i<nums.length;i++){
            sum+=i;
            curr+=nums[i];
        }
        sum+=nums.length;
        return sum-curr;
    }
}