class Solution {
    public double myPow(double x, int n) {
        if(n==0)return 1.0;
        if(n==1)return x;
        double temp=n;
        if(n<0) temp=-(double)n;
        double ans=myPow(x,(int)(temp/2));
       
        if(temp%2==0){
            if(n>0)return ans*ans;
            else return 1/(ans*ans);
        }
        else{
            if(n>0) return ans*ans*x;
            else return 1/(ans*ans*x);
        }
    }
}