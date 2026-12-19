class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)return false;
        if(x>0 && x<10) return true;
        int temp = 0;
        int newn=x;
        while(newn>0){
            int mod = newn%10;
            temp = temp*10+mod;
            newn=newn/10;
        }
        if(temp==x) return true;
        else return false;
        
    }
}