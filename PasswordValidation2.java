import java.util.Scanner;
class PasswordValidation2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Password:");
        String s = sc.nextLine();
        if(s.length() >= 8 &&
           s.matches(".*[A-Z].*") && s.matches(".*[a-z].*") && s.matches(".*[0-9].*") 
        ) {

            System.out.println("Valid Strong Password");
        }
        else {
            System.out.println("Invalid Password");
        }
    }
}