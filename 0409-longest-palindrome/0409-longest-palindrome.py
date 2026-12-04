class Solution(object):
    def longestPalindrome(self, s):
        freq={}
        st=set()
        length=0
        for i in s:
            if i in st:
                st.remove(i)
                length+=2
            else:
                st.add(i)
                
        
        if len(st)>0:
            length+=1
        return length
       