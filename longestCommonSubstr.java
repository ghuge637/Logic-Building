class Solution {
    public int longestCommonSubstr(String str1, String str2) {
       int max = 0; int[][] dp = new int[str1.length()+1][str2.length()+1];

        for(int i=1;i<=str1.length();i++){

            for(int j = 1; j<=str2.length();j++){

                if(str1.charAt(i-1)==str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + 1;   // dp[i-1][j-1] check last value and add 1.
                    max = Math.max(max,dp[i][j]);
                }else{
                    dp[i][j]=0;   //if match not find insert direct 0 in dp array.
                }

            }
        }
        return max;
        
    }
}
