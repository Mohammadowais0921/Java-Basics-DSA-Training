class EvenNumbersArrays {
    public static int sumofEven(int nums[]) {
        int sum = 1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 != 0) {
                sum = sum * nums[i];
            }
        }
        System.out.println("The sum of even in array is:" + sum);
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = { 4, 9, 12, 35, 22, 14 };
        sumofEven(nums);

    }
}
