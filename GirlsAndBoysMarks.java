import java.util.Scanner;
class GirlsAndBoysMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the gender: ");
        String gender = sc.nextLine();
        int[] marks = { 14, 23, 31, 67, 32, 75 };
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            if (gender.equals("girl")) {
                if (i % 2 == 0) {
                    sum += marks[i];
                } else if (gender.equals("boy")) {
                    if (i % 2 != 0) {
                        sum += marks[i];
                    }
                }
            }
            System.out.println("Sum = " + sum);
        }
    }
}
// import java.util.Scanner;

// class GirlsAndBoysMarks {
// public static void main(String[] args) {
// int[] marks = { 14, 23, 31, 67, 32, 75 };
// Scanner sc = new Scanner(System.in);
// System.out.print("Enter the gender:");
// String gender = sc.nextLine();
// // char gender='g';
// int sum = 0;
// if (gender == "g") {
// for (int i = 0; i < marks.length; i += 2) {
// sum += marks[i];
// }
// } else {
// for (int i = 1; i < marks.length; i += 2) {
// sum += marks[i];
// }
// }
// System.out.println(sum);
// }
// }
