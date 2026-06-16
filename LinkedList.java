import java.util.*;

public class LinkedList {
    public static void main(String[] args) {
        java.util.LinkedList<Integer> lis = new java.util.LinkedList<Integer>();
        lis.add(10);
        lis.add(20);
        lis.add(30);
        lis.add(40);
        lis.add(1, 12);
        for (int i = lis.size() - 1; i >= 0; i--) {
            System.out.println(lis.get(i));
        }
    }
}
