import java.util.*;

class StackArray {
    int top = -1;
    int[] arr;
    int size;

    public StackArray(int size) {
        this.size = size;
        this.arr = new int[size];
    }

    public void push(int data) {
        if (top == size - 1) {
            System.out.println("Stack Overflow");
        } else {
            arr[++top] = data;
        }
    }

    public void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
        } else {
            top--;
        }
    }

    public void display() {
        if (top == -1) {
            System.out.println("Empty Stack");
        } else {
            System.out.println("Stack Elements:");
            for (int i = top; i >= 0; i--) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Stack Size:");
        int size = sc.nextInt();

        StackArray stack = new StackArray(size);

        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < size; i++) {
            int data = sc.nextInt();
            stack.push(data);
        }

        stack.pop(); 

        stack.display();
    }
}