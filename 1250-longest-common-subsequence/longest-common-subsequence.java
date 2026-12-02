class Solution {

    public int f(int s1, int s2, String text1, String text2,int[][] dp){
        if(s1<0 || s2<0) return 0;
        if(dp[s1][s2]!=-1) return dp[s1][s2];
        if(text1.charAt(s1)==text2.charAt(s2))
        return dp[s1][s2] = 1+f(s1-1,s2-1,text1,text2,dp);
        return dp[s1][s2] = Math.max(f(s1-1,s2,text1,text2,dp),f(s1,s2-1,text1,text2,dp));
    }
    
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] dp = new int[text1.length()][text2.length()];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }

      return f(text1.length()-1, text2.length()-1, text1, text2,dp);
    }
}