class Solution {
    public int f(int i, int[] arr,int[] dp){

        if(i<0) return 0;

        if(dp[i] != -1) return dp[i];
        int Ntake = f(i-1,arr,dp);
        int take = arr[i] + f(i-2,arr,dp);

        return dp[i] = Math.max(Ntake,take);
    }

    public int f1(int i, int[] arr,int[] dp){

        if(i>=arr.length) return 0;

        if(dp[i] != -1) return dp[i];
        int Ntake = f1(i+1,arr,dp);
        int take = arr[i] + f1(i+2,arr,dp);

        return dp[i] = Math.max(Ntake,take);
    }

    public int rob(int[] nums) {
        if(nums.length == 0) return 0;
        if(nums.length == 1) return nums[0];

        int[] dpl = new int[nums.length];
        int[] dpr = new int[nums.length];

        Arrays.fill(dpl,-1);
        Arrays.fill(dpr,-1);
        return Math.max(f(nums.length-2,nums,dpl),f1(1,nums,dpr));
    }
}