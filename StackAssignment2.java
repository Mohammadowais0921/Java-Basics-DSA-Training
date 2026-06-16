import java.util.*;

// class StackAssignment2 {
//     public static void main(String[] args) {
//         int[] arr = { 5, 7, 9, 24 };
//         Stack<Integer> stack = new Stack<Integer>();
//         int res = -1;
//         for (int i = arr.length - 1; i >= 0; i--) {
//             if (stack.isEmpty() && arr[i]) {
//                 res = -1;
//             } else {
//                 stack.push(arr[i]);
//             }

//         }
//     }
// }
class StackAssignment2 {
    public static int[] nextGreaterEle(int[] nums) {
        Stack<Integer> stack = new Stack<Integer>();
        int n = nums.length;
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }
            res[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(nums[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = { 5, 7, 9, 24 };
        int[] result = nextGreaterEle(arr);
        System.out.println(Arrays.toString(result));
    }
}