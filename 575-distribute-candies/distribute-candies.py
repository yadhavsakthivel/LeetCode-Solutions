class Solution(object):
    def distributeCandies(self, candyType):
        sets=set(candyType)
        ans=list(sets)
        count=0
        for i in range(len(ans)):
            if count<len(candyType)//2:
                count+=1
        return count
        