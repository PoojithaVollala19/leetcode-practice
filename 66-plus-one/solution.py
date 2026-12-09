// 0 ms | 12.5 MB
class Solution(object):
    def plusOne(self, digits):
        """
        :type digits: List[int]
        :rtype: List[int]
        """
        s=''
        pos=''
        l=[]
        for i in digits:
            s+=str(i)
            po=int(s)+1
            pos=str(po) 
        for i in pos:
            l.append(int(i))
        return l
        
            