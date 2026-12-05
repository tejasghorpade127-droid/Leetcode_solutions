class Solution(object):
    def longestCommonPrefix(self, strs):
        strs.sort()
        res=""
        temp1=""
        temp2=""
        first=strs[0]
        last=strs[-1]
        for i in range(min(len(first),len(last))):
            temp1+=first[i]
            temp2+=last[i]
            if temp1==temp2:
                res+=first[i]
               
            else:
                break
        return res