class Solution 
{
    public int evalRPN(String[] tokens) 
    {
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < tokens.length; i++)
        {
            String c = tokens[i];

            if (!c.equals("+") && !c.equals("-") && !c.equals("*") && !c.equals("/"))
            {
                stack.push(Integer.parseInt(c));
            }
            else
            {
                int a = stack.pop();
                int b = stack.pop();

                if(c.equals("+"))
                    stack.push(b + a);

                if(c.equals("-"))
                    stack.push(b - a);

                if(c.equals("/"))
                    stack.push(b / a);

                if(c.equals("*"))
                    stack.push(b * a);
            }
        }

        return stack.pop();
    }
}