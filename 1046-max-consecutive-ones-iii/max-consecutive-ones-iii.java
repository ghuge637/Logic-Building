class Solution {
    public int longestOnes(int[] nums, int k) {
        // int r = 0, l = 0, max = 0; int z = 0;

        // while(r<nums.length){
        //     if(nums[r]==0) z++;
        //     if(z>k){
        //         if(nums[l]==0) z--;
        //         l++;
        //     }
        //     if(z<= k){
        //         max = Math.max(max, r-l+1);
        //     }
        //     r++;  
        // }
        int l=0, count = 0; int max = 0;

        for(int r=0; r<nums.length;r++){
            if(nums[r] == 0){
                count++;
            }
            if(count>k){
                if(nums[l]==0) count--;
                l++;
            }
            if(count<=k){
                 max = Math.max(max,r-l+1);
            }
           
        }
        return max;
    }
}