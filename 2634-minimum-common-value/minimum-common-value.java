class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        HashSet<Integer>set=new HashSet<>();
        for(int i=0; i<n1; i++)
        {
            set.add(nums1[i]);
        }
        for(int j=0; j<n2; j++)
        {
            if(set.contains(nums2[j]))
            {
                return nums2[j];
            }
        }
        return -1;
    }
}