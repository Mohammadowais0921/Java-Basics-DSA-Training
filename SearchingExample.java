import java.util.*;

class SearchingExample {
    public static int linearSearch(int[] arr, int target) {
        int index = -1;
        boolean find = false;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                index = i;
                find = true;
            }
        }
        if (find==true) {
            System.out.println("Element found at index: " + index);
            return index;
        } else {
            System.out.println("Element not found!!!");
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter " + size + " array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter an element to search!!");
        int target = sc.nextInt();
        System.out.println(linearSearch(arr, target));
        sc.close();
    }
}
