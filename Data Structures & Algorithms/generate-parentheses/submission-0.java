class Solution {
    public List<String> generateParenthesis(int n) {
// We can only add an open parenthesis if open < n
// We can only add a closed parenthesis if closed < open
//Valid if and only if open == closed == n 
        List<String> response = new ArrayList<>();
        Stack<Character> stack = new Stack<>();
        backtrack(n,0,0,stack,response);
        return response;
    }

    private void backtrack(int n, int opened, int closed, Stack<Character> stack, List<String> response){
        if (opened == closed && opened == n){
       StringBuilder sb = new StringBuilder();
            for (char c : stack) {
                sb.append(c);
            }
            response.add(sb.toString());
            return;
        }
        //Adding an open parenthesis
        if (opened < n){
            stack.push('(');
            backtrack(n, opened+1,closed,stack,response);
            stack.pop();
        }
        //Adding a closed parenthesis
        if (closed<opened){
            stack.push(')');
            backtrack(n, opened,closed+1,stack,response);
            stack.pop();
        }
    }
}
