class Solution {
    public int solve(int i, int[] arr, int buy, int k, int[][][] dp){
        if(i==arr.length || k == 0) return 0;

        if(dp[i][buy][k]!=-1)return dp[i][buy][k];

        int profit = 0;
        if(buy==0){
            profit = Math.max(-arr[i]+solve(i+1,arr,1,k,dp),solve(i+1,arr,0,k,dp));
        }
        else{
            profit = Math.max(arr[i]+solve(i+1,arr,0,k-1,dp),solve(i+1,arr,1,k,dp));
        }

        return dp[i][buy][k] = profit;
    }
    public int maxProfit(int k, int[] prices) {
        int[][][] dp = new int[prices.length][2][k+1];

        for(int i=0; i<prices.length; i++){
            for(int j = 0; j<2; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }

        return solve(0,prices,0,k,dp);
    }
}