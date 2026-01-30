import java.util.*;
class Solution {
    public int totalFruit(int[] fruits) {

        int n = fruits.length;
        int low =0, high=0;
        int res=0;

        Map<Integer,Integer> f = new HashMap<>();

         while (high < n) {

            int fruit = fruits[high];       // add fruit present at high
            f.put(fruit, f.getOrDefault(fruit, 0) + 1);
            high++;

             while (f.size() > 2) {
                int leftFruit = fruits[low];
                f.put(leftFruit, f.get(leftFruit) - 1);

                if (f.get(leftFruit) == 0)
                    f.remove(leftFruit);
                low++;
            }
            int len=high-low;        // calculate max window size
            res=Math.max(res,len);
        }
        return res;
    }
}
