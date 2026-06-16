import java.util.Scanner;

class CheckPos1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        if (x > 0 && y > 0) {
            System.out.println("It is in Quadrant 1");
        } else if (x < 0 && y > 0) {
            System.out.println("It is in Quadrant 2");
        } else if (x < 0 && y < 0) {
            System.out.println("It is in Quadrant 3");
        } else {
            System.out.println("It is in Quadrant 4");
        }
    }
}
