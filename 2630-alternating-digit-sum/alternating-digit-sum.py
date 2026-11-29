class Solution(object):
    def alternateDigitSum(self, n):
        ans=[]
        while n>0:
            digit=n%10
            ans.append(digit)
            n/=10
        ans.reverse()
        sum1=0
        sum2=0
        for i in range(len(ans)):
            if i%2==0:
                sum1+=ans[i]
            else:
                sum2-=ans[i]

        return sum1+sum2