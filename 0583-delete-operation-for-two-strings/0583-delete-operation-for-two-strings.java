class Solution {
    public static int solve(int i,int j , String w1,String w2,int c,int[][] dp){
        if(i==w1.length() || j==w2.length())
        return 0;

        if(dp[i][j]!=-1)
        return dp[i][j];

        if(w1.charAt(i)==w2.charAt(j)){
            return dp[i][j]=1+solve(i+1,j+1,w1,w2,c+1,dp);
        }
        else{
            int c1 = solve(i,j+1,w1,w2,c,dp);
            int c2=solve(i+1,j,w1,w2,c,dp);
            return dp[i][j]=Math.max(c1,c2);
        }
    }
    public int minDistance(String word1, String word2) {
        int m=  word1.length();
        int n =word2.length();
        int[][] dp = new int[m][n];
        for(int[] i:dp)
        Arrays.fill(i,-1);
        if(word1.equals(word2)) return 0;
        int ans= solve(0,0,word1,word2,0,dp);
        if(ans==0)
        return word1.length()+word2.length();

        else return m+n-2*ans;
    }
}