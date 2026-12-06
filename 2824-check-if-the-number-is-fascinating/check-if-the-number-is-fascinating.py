class Solution(object):
    def isFascinating(self, n):
        num=str(n)+str(2*n)+str(3*n)
        
        if len(num)==9 and set(num)==set("123456789"):
            return True
        else:
            return False