class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();
        for(String n : tokens){
            if( n.equals("+") || n.equals("*") || n.equals("-") || n.equals("/")){
                int a = s.pop();
                int b = s.pop();
                int ans = 0;
                switch (n) {
                    case "+" -> ans = a+b;
                    case "*" -> ans = a*b;
                    case "/" -> ans = b/a;
                    default  -> ans = b-a;
                }
                s.push(ans);
            }else{
                s.push(Integer.parseInt(n));
            }
        }
        return s.pop();
    }
}