class Solution {
    public int[] runningSum(int[] nums) {
        int sum = 0;
        for(int i = 1; i<nums.length; i++){
            sum=nums[i]+nums[i-1];    // add current no. with prev no.
            nums[i]=sum;              // store the sum in current pos. of same array
        }
        return nums;
    }
}
