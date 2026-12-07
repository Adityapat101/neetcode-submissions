class Solution 
{
    public String removeStars(String s) 
    {
        // go thoruhg the string, use a stack and pop whenever a star is there
        Deque<Character> stack = new ArrayDeque<>(); 

        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);

            if(!(c == '*'))
            {
                stack.push(c);
            }
            else
            {
                stack.pop();
            }
        }

        Deque<Character> s2 = new ArrayDeque<>();
        String b = "";
        while(!stack.isEmpty())
        {
            s2.push(stack.pop());
        }
        while(!s2.isEmpty())
        {
            b+=s2.pop();
        }
        return b;
    }
}
