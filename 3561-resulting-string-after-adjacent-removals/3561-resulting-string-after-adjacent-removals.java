class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            
            if (!stack.isEmpty()) {
                int diff = Math.abs(stack.peek() - current);
                if (diff == 1 || diff == 25) {
                    stack.pop();
                    continue;
                }
            }
            stack.push(current);
        }
        
        StringBuilder sb = new StringBuilder();
        for (char ch : stack) {
            sb.append(ch);
        }
        return sb.toString();
    }
}
