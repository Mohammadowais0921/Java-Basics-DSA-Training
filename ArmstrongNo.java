import java.util.Scanner;

class ArmstrongNo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number ");
        int n = sc.nextInt();
        int sum = 0;
        int temp = n;
        while (temp != 0) {
            int r = temp % 10;
            sum = sum + (r * r * r);
            temp = temp / 10;
        }
        if (sum == n) {
            System.out.println(" is an Armstrong number");
        } else {
            System.out.println(" is not an Armstrong number");
        }
    }
}
