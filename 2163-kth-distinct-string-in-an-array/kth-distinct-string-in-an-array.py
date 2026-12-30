class Solution(object):
    def kthDistinct(self, arr, k):
        n=len(arr)
        ans=[]
        for i in range(n):
            if arr.count(arr[i])==1:
                ans.append(arr[i])
        if len(ans)<k:
            return ""
        return ans[k-1]