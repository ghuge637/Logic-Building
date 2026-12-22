class Solution {
    public int findDuplicate(int[] nums) {
        HashSet<Integer> see = new HashSet<>();

        for(int i = 0; i<nums.length; i++){
            if(!see.add(nums[i])){
                return nums[i];
            }
        }

        return -1;
    }
}