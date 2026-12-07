class Solution {
    public int repeatedNTimes(int[] nums) {
        HashMap<Integer, Integer>map=new HashMap<>();
        int n=nums.length;
        int count=0;
        for(int i=0; i<n; i++)
        {
            for(int j=i+1; j<n; j++)
            {
                if(nums[i]==nums[j])
                {
                    return nums[i];
                }
            }
        }
        return -1;
    }
}