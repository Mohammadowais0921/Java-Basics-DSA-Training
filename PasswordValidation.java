import java.util.Scanner;
class PasswordValidation {
    // public static void main(String[] args) {
    // Scanner sc=new Scanner(System.in);
    // System.out.println("Enter a password:");
    // String pass=sc.nextLine();
    // if(pass.length()>=8){
    // else if(pass.contains("A")&& pass.contains("a")&& pass.contains("1-9")&&
    // pass.contains("@")){
    // System.out.println("Your password is strong");
    // }
    // else{
    // System.out.println("Your password is weak");
    // }
    // }}
    public static void main(String[] args) {
        // String s = "Bits8429";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a password");
        String s=sc.nextLine();
        char[] chr = s.toCharArray();
        int ucount = 0;
        int lcount = 0;
        int dcount = 0;
        int scount = 0;
        int len = s.length();
        if (len >= 8) {
            for (char c : chr) {
                if (c >= 'A' && c <= 'Z') {
                    ucount++;
                } else if (c >= 'a' && c <= 'z') {
                    lcount++;
                } else if (c >= '0' && c <= '9') {
                    dcount++;
                } else {
                    scount++;
                }
            }
        } else {
            System.out.println("The password is less than 8 ");
        }
        if (len >= 8 && ucount > 0 && lcount > 0 && dcount > 0 && scount > 0) {
            System.out.println("Valid Strong Password");
        } else {
            System.out.println("Invalid ");
        }
    }
}