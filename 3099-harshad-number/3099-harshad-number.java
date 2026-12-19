class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int temp=x;
        int c=0;
        while(temp>0){
            int mod=temp%10;
            c+=mod;
            temp/=10;
        }
        if(x%c==0)return c;
        else return -1;
    }
}