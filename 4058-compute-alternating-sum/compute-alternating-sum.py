class Solution(object):
    def alternatingSum(self, nums):
        sums=0
        for i in range(len(nums)):
            if i%2==0:
                sums+=nums[i]
            else:
                sums-=nums[i]
        return sums
        