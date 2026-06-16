import java.util.Scanner;

class PlacementEligableNestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the cgpa");
        float cgpa = sc.nextFloat();
        if (cgpa >= 7.5f) {
            System.out.println("Enter the number of backlogs");
            int back = sc.nextInt();
            if (back <= 2) {
                System.out.println("Enter your coding score");
                int coding = sc.nextInt();
                if (coding >= 2) {
                    System.out.println("Enter your communication score");
                    int comm = sc.nextInt();
                    if (comm >= 60) {
                        System.out.println("Eligable for placements!!");
                    } else {
                        System.out.println("Improve your communication skills");
                    }
                } else {
                    System.out.println("Improve your coding skills");
                }
            } else {
                System.out.println("Clear your backlogs");
            }
        } else {
            System.out.println("Cgpa not satisfied");
        }
    }
}
