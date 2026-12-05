class Solution {
    public int solve(int i, int[] arr, int buy, int cap,int[][][] dp){
        if(i==arr.length || cap==0)return 0;
        if(dp[i][buy][cap]!=-1) return dp[i][buy][cap];

        int profit = 0;
        if(buy==0){
            profit = Math.max(
                -arr[i]+solve(i+1, arr, 1, cap,dp),
                solve(i+1, arr, 0, cap,dp)
            );
        }else{
            profit = Math.max(arr[i]+solve(i+1,arr,0,cap-1,dp),solve(i+1, arr,1,cap,dp));
        }
        return dp[i][buy][cap] = profit;
    }
    public int maxProfit(int[] prices) {
        int[][][] dp = new int[prices.length][2][3];
        for(int i=0; i<prices.length; i++){
            for(int j = 0; j<2; j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return solve(0,prices,0,2,dp);
    }
}