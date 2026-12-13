class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, (a,b)-> 
        {if(a[1]!=b[1]) { return Integer.compare(a[1],b[1]); }
        else
        {
            return Integer.compare(a[0],b[0]);
        }}
        );
        int j=pairs[0][1];
        int c=1;
       
        for(int i=1;i<pairs.length;i++){
            int st = pairs[i][0];
            if(j<st){c++;
            j=pairs[i][1];
            }
        }
        return c;
    }
}