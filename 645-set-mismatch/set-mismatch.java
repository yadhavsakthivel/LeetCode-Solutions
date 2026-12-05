class Solution {
    public int[] findErrorNums(int[] nums) {
        int n=nums.length;
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int num:nums)
        {
            if(map.containsKey(num))
            {
                map.put(num, map.get(num)+1);
            }
            else
            {
                map.put(num, 1);
            }
        }
        int mis=0, dup=0;
        for(int i=1; i<=n; i++)
        {
            if(map.containsKey(i))
            {
                if(map.get(i)==2)
                {
                    dup=i;
                }
            }
            else
            {
                mis=i;
            }
        }
        return new int[]{dup, mis};
    }
}