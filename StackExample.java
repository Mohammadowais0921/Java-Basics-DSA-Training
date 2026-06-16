import java.util.*;;

class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<String>();
        stack.push("apple");
        stack.push("Banana");
        stack.push("Mango");
        stack.push("Mango");
        stack.push("Kiwi");
        stack.pop();

        System.out.println(stack);
        System.out.println(stack.size());
        System.out.println(stack.isEmpty());
        System.out.println(stack.contains("pineapple"));
        System.out.println(stack.peek());
        System.out.println(stack.capacity());

    }
}
