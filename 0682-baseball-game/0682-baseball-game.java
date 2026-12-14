class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<operations.length;i++){
            String str=operations[i];
            if(str.equals("+")){
                int op1=stack.pop();
                int op2=stack.pop();
                stack.push(op2);
                stack.push(op1);
                stack.push(op1+op2);
            }else if(str.equals("D")){
                int op=stack.peek();
                stack.push(op*2);
            }else if(str.equals("C")){
                stack.pop();
            }else{
                stack.push(Integer.parseInt(str));
            }
        }
        // System.out.println(stack);
        int sum=0;
        for(Integer i:stack){
            // System.out.println(i);
            sum+=(int)i;
        }
        return sum;
    }
}