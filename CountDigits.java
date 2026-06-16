public class CountDigits {
     public static void main(String args[]) {
        int n = 12344;
        int count = 0, rem;

        while (n > 0) {
            rem = n % 10;
            count++;
            n = n / 10;
        }
        System.out.println("Count of given number is :" + count);
    }
}

