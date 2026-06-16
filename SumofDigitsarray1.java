class SumofDigitsarray1 {
    public static void main(String[] args) {
        int[] arr = { 54, 93, 12, 65 };

        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            int sum = 0;
            while (num > 0) {
                int rem = num % 10;
                sum = sum + rem;
                num = num / 10;
            }
            System.out.println(sum);
        }
    }
}
