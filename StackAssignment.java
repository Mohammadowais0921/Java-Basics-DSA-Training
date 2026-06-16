import java.util.*;
class StackAssignment {
    public static void main(String[] args) {
        Stack<Character> ch = new Stack<Character>();
        String s = "{([{})}";
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '{' || s.charAt(i) == '(' || s.charAt(i) == '[') {
                ch.push(s.charAt(i));
            } else {
                char top = ch.peek();
                if (s.charAt(i) == '}' && top == '{') {
                    ch.pop();
                }
                if (s.charAt(i) == ']' && top == '[') {
                    ch.pop();
                }
                if (s.charAt(i) == ')' && top == '(') {
                    ch.pop();
                }
            }
        }
        if(ch.isEmpty()){
            System.out.println("True Balanced");
        }
        else{
            System.out.println("False not balanced");
        }
    }
}
