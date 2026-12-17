class Solution {
    public int maxProfit(int[] nums) {
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = 0;
        for(int i=0; i<n ; i++){
            if(nums[i]<min){
                min = nums[i];
            }
            else if(nums[i] - min >max){
                max = nums[i] - min;
            }
        }
        return max;
    }
}