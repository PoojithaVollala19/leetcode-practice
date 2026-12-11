// 1 ms | 42.2 MB
class Solution {
    public String toLowerCase(String s) {
        StringBuilder s1=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c>='A'&&c<='Z')
            s1.append((char)(c+('a'-'A')));
            else
            s1.append(c);
        }
        return s1.toString();
    }
}