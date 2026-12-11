// 1 ms | 42.1 MB
class Solution {
    public String toLowerCase(String s) {
        StringBuilder s1=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)>='A'&&s.charAt(i)<='Z')
            s1.append((char)(s.charAt(i)+('a'-'A')));
            else
            s1.append(s.charAt(i));
        }
        return s1.toString();
    }
}