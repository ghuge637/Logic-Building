class Solution {
    public int solve(int i,int[] arr,int buy,int[][] dp){
        if(i==arr.length) return 0;

        if(dp[i][buy]!=-1) return dp[i][buy];

        int profit = 0;
        if(buy==0){
            profit = Math.max(-arr[i]+solve(i+1,arr,1,dp),
                            solve(i+1,arr,0,dp)
                        );
        }else{
             profit = Math.max(arr[i]+solve(i+1,arr,0,dp),
                            solve(i+1,arr,1,dp)
                        );
        }
        return dp[i][buy] = profit;
    }

    public int maxProfit(int[] prices) {
        int[][] dp = new int[prices.length][2];

        for(int i=0; i<dp.length; i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(0,prices,0,dp);
    }
}