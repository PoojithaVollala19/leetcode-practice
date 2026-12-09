// 5 ms | 42.6 MB
class Solution {
    public String removeOuterParentheses(String s) {

        StringBuilder result = new StringBuilder();
        int count = 0;

        for(int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if(ch=='(')
            {
            count++;
            if(count>1)
            result.append(ch);

            }
            else
            {
            count--;
            if(count>=1)
            result.append(ch);
            
            }
            

        }

        return result.toString();
    }
}