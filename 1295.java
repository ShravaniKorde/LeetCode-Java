class Solution {
    public int findNumbers(int[] nums) {

        int count=0, digits;
        for(int i = 0; i<nums.length; i++){
             digits=0;
            while(nums[i]!=0){      // count digits in the no.
                nums[i]=nums[i]/10;  
                digits++;
            }
            if(digits%2==0)      // if digits are even incr count
                count++;
        }
        return count;
       
    }
}
