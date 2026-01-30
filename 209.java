class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int n = nums.length;
        int left = 0, right = 0, sum = 0;
        int minLen = Integer.MAX_VALUE;

         while (right < n){
            sum+=nums[right];
            right++;

            while(sum>=target){
                int currWin = right-left;
                minLen=Math.min(minLen,currWin);
                sum-=nums[left];
                left++;
            }
        }
        return (minLen==Integer.MAX_VALUE)?0:minLen;
        
    }
}
