class Solution {
    public int hammingWeight(int n) {
        int temp=n;
        int c=0;
        while(temp>0){
            if(temp&1==1) c++;
            temp=temp>>1;
        }
        return c;
    }
}