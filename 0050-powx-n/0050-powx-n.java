class Solution {
    public double myPow(double x, int n) {
        if(n==0)return 1.0;
        if(n==1)return x;
        double t=(double)n;
        if(n<0)
        t=-(double)(n);
       
        double res = myPow(x,(int)t/2);
        if(t%2==0)
        {   if(n<0) return 1/(res*res);
            else return (res*res);
            }
        else
       { 
        if(n<0)
        return 1/(x*res*res);
        else
        return (x*res*res);}
        
    }
}