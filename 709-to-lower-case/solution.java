// 0 ms | 42.4 MB
class Solution {
    public String toLowerCase(String s) {
       // StringBuilder s1=new StringBuilder();
        // for(int i=0;i<s.length();i++)
        // {
        //     char c=s.charAt(i);
        //     if(c>='A'&&c<='Z')
        //     s1.append((char)(c+('a'-'A')));
        //     else
        //     s1.append(c);
        // }
        char[] s1=s.toCharArray();
        for(int i=0;i<s1.length;i++)
        {
            char c=s1[i];
            if(c>='A'&&c<='Z')
            s1[i]=(char)(c+('a'-'A'));
        }
        return new String(s1);
    }
}