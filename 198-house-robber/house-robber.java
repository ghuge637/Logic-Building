class Solution {
    // public int robMax(int[] arr){
    //     int pre = arr[0];
    //     int pre2 = 0;
    //     int max = 0;

    //     for(int i=0; i<arr.length; i++){
    //         int pic = arr[i]; if(i>1) pic += arr[i-2];
    //         int notpic = pre;
    //         max = Math.max(pic, notpic);
    //         pre2 = pre; pre2 = max;

    //     }

    //     return max;
    // }

    public int rob(int[] nums) {
        int twoBack = 0;
        int oneBack = 0;

        for (int money : nums) {
            int current = Math.max(oneBack, twoBack + money);
            twoBack = oneBack;
            oneBack = current;
        }

        return oneBack;
    //    int[] arr = new int[nums.length-1];
    //    int[] arr2 = new int[nums.length-1];
    //     if(nums.length == 1) return nums[0];
    //    for(int i=0; i<nums.length; i++){
    //     if(i != 0) arr[i-1] = nums[i-1];
    //     if(i != nums.length-1) arr2[i] = nums[i];
    //    }

    //    return Math.max(robMax(arr), robMax(arr2));
    }
}