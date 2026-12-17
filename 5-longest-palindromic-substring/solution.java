// 17 ms | 42.9 MB
class Solution {
    public String longestPalindrome(String s) {
        // int l=0,r=s.length()-1;
        // while(l<=r){
        //     if(s.charAt(l)!=s.charAt(r))
        //     {
        //     l++; r--;}
        // }
        // for(int i=l;i<=right;i++)
        
        // return r-l;
        int n=s.length(),start=0,maxlen=0;
        for(int i=0;i<n;i++)
        {
            int l=i,r=i;
            while(l>=0&&r<n&&s.charAt(l)==s.charAt(r))
            {
                if(r-l+1>maxlen)
                {
                    start=l;
                    maxlen=r-l+1;
                }
                l--;
                r++;

            }
            l=i;
            r=i+1;
            while(l>=0&&r<n&&s.charAt(l)==s.charAt(r))
            {
                if(r-l+1>maxlen)
                {
                    start=l;
                    maxlen=r-l+1;
                }
                l--;
                r++;

            }
        }
        return s.substring(start,start+maxlen);
    }
}