import java.util.*;

class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data = data;
        this.next = null;
    }
} 
class SingleLinkedListInsertAtEnd {
    Node head;

    public void insertAtEnd(int newdata) {
        Node newnode = new Node(newdata);
        if (head == null) {
            head = newnode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
        }
    }
    public void db(){
         if(head==null){
             return;
         }
         else{
             Node temp=head;
             head=temp.next;
         }
    }

    public void display() {
        if (head == null) {
            System.out.println("Empty Linked List!!");
        } else {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
            }
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        SingleLinkedListInsertAtEnd sll = new SingleLinkedListInsertAtEnd();
        for (int i = 0; i < n; i++) {
            System.out.print("Enter value: ");
            int value = sc.nextInt();
            sll.insertAtEnd(value);
        }
        sll.db();
        sll.display();
    }
}
