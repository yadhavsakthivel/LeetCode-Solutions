import java.util.*;
class Solution {
    public int absDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int n=nums.length;
        int sum1=0;
        int sum2=0;
        for(int i=n-1; i>=n-k; i--)
        {
            sum1+=nums[i];
        }
        for(int i=0; i<k; i++)
        {
            sum2+=nums[i];
        }
        return Math.abs(sum1-sum2);
    }
}