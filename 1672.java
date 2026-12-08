class Solution {
    public int maximumWealth(int[][] accounts) {
        int maxWealth = 0;
        int rows = accounts.length;
        int cols = accounts[0].length;

        for(int i=0;i<rows;i++){
            int wealth=0;                          // wealth is 0 initially for each customer
            for(int j=0; j<cols; j++){
                wealth+=accounts[i][j];
            }
            maxWealth=Math.max(wealth,maxWealth);  //update maxWealth with maximum no.
        }
        return maxWealth;
    }
}

// TC: O(m × n), where m = customers and n = banks.
// SC: O(1) only few variables used.
