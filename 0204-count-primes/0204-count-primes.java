class Solution {
    public int countPrimes(int n) {
        if(n<2)return 0;
        int[] prime=  new int[n];
        Arrays.fill(prime,0);
        prime[0]=-1;
        prime[1]=-1;
        int c=0;
        //fill 0 when it is prime
        for(int i=2;i*i<n;i++){
            if(prime[i]==0){
                //it is prime so its multiples are comp
                for(int j=i*i;j<n;j+=i){
                    prime[j]=-1;

                }
            }
           
        }
        for(int i=2;i<n;i++){
            if(prime[i]==0){c++;
            //System.out.println(i);}
        }
        
    }
    return c;
}


}