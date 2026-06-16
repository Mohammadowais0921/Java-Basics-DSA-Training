import java.util.*;

class SearchExample2 {
     public static int binarySearch(int[] arr, int target, int low, int high) {
          while (low <= high) {
               int mid = (low + high) / 2;
               if (arr[mid] == target) {
                    return mid;
               } else if (target < arr[mid]) {
                    high = mid - 1;

               } else {
                    low = mid + 1;
               }
          }
          return -1;
     }

     public static void main(String[] args) {
          int[] arr = { 10, 20, 30, 40, 50, 60, 70, 80 };
          int target = 600;
          int high = arr.length - 1;
          int low = 0;
          int res = binarySearch(arr, target, low, high);
          if (res != -1) {
               System.out.println("element found at index:" + res);
          } else {
               System.out.println("Element not found");
          }

     }
}
