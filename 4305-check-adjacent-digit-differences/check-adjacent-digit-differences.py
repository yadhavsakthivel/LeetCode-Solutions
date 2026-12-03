class Solution(object):
    def isAdjacentDiffAtMostTwo(self, s):
        ans=list(map(int, s))
        for i in range(len(ans)-1):
            if abs(ans[i]-ans[i+1])>2:
                return False
        return True
        