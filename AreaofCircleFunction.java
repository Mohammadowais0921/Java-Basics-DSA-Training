import java.util.Scanner;;

class AreaofCircleFunction {
    public static int area(float r) {
        int res = (int) (3.14 * r * r);
        System.out.println("The Area of circle is" + res);
        return res;
    }

    public static void main(String[] args) {
        float pi = 3.14f;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius");
        int r = sc.nextInt();
        area(r);
    }
}
