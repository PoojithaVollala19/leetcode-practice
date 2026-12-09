// 179 ms | 12.3 MB
class Solution(object):
    def isValid(self, s):
        lens= -1
        while lens != len(s):
            lens = len(s)
            s = s.replace("()", "").replace("{}", "").replace("[]", "")
        return s == ""
            
        
            
            
            
        