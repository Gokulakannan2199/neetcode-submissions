class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> numbers = new Stack<>();

        for(int i = 0; i < tokens.length; i++) {
            if(tokens[i].equals("+")) {
                numbers.push(numbers.pop() + numbers.pop());
            }
            else if(tokens[i].equals("-")) {
                int val1 = numbers.pop();
                int val2 = numbers.pop();
                numbers.push(val2 - val1);
            } 
            else if(tokens[i].equals("*")) {
                numbers.push(numbers.pop() * numbers.pop());
            }
            else if(tokens[i].equals("/")) {
                int val1 = numbers.pop();
                int val2 = numbers.pop();
                numbers.push(val2 / val1);
            }
            else {
                numbers.push(Integer.parseInt(tokens[i]));
            }
        }

        return numbers.pop();


    }
}
