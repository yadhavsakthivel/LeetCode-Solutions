class Solution(object):
    def dominantIndex(self, nums):
        ans=[]
        n=len(nums)
        for i in range(n):
            ans.append(nums[i])
        sets=sorted(set(ans))
        num1=sets[-1]
        if len(sets)==1:
            return nums.index(num1)
        num2=sets[-2]
        if num2*2<=num1:
            return nums.index(num1)
        return -1