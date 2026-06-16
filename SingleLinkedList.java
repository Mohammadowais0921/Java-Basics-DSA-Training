import java.util.*;

class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class SingleLinkedList {
    Node head;

    public void inserAtbegin(int newdata) {
        Node newNode = new Node(newdata);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
    }
    

    public void display() {
        if (head == null) {
            System.out.println("Empty Linked List!!");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data+" ->");
                temp = temp.next;
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        SingleLinkedList sll = new SingleLinkedList();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            int value = sc.nextInt();
            sll.inserAtbegin(value);
        }
        sll.display();

    }
}
