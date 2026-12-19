class Solution {
    public boolean isArraySpecial(int[] nums) {
        int n=nums.length;
        if(nums[0]%2==0)
        {
            for(int i=1; i<n; i+=2)
            {
                if(nums[i]%2==0)
                {
                    return false;
                }
            }
            for(int i=2; i<n; i+=2)
            {
                if(nums[i]%2!=0)
                {
                    return false;
                }
            }
        }
        else
        {
            for(int i=1; i<n; i+=2)
            {
                if(nums[i]%2!=0)
                {
                    return false;
                }
            }
            for(int i=2; i<n; i+=2)
            {
                if(nums[i]%2==0)
                {
                    return false;
                }
            }
        }
        return true;
    }
}