import java.util.Scanner;

class LargestElementofarray {
    public static void main(String[] args) {
        // int[] arr={4,6,12,89,45,34};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array!!");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 1; i < size; i++) {
            System.out.println("Enter the array element:" + i);
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Largest element in the array is: " + max);
    }
}
