class Solution(object):
    def findLucky(self, arr):
        ans=-1
        for i in arr:
            if arr.count(i)==i:
                if i>ans:
                    ans=i

        return ans