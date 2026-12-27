class Solution {
    public boolean isValid(String s) {
        Stack<Character> arr=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{')
            {
                arr.push(ch);
            }
            if(ch==')')
            {
                if(!arr.isEmpty() && arr.pop()=='(')
                {
                    continue;
                }
                else
                {
                    return false;
                }
            }
            if(ch=='}')
            {
                if(!arr.isEmpty() && arr.pop()=='{')
                {
                    continue;
                }
                else
                {
                    return false;
                }
            }
            if(ch==']')
            {
                if(!arr.isEmpty() && arr.pop()=='[')
                {
                    continue;
                }
                else
                {
                    return false;
                }
            }
        }
        if(arr.isEmpty())
        {
            return true;
        }
        return false;
    }
}