import java.util.Scanner;

class Vote {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        // String result=(age>=18)?("Eligible to vote"):("Not Eligible to vote");
        // System.out.println(result);
        System.out.println((age > 18) ? ("Eligable to vote") : ("Not Eligible to vote"));
    }
}
