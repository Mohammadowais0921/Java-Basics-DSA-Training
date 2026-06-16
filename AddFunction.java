class AddFunction {
    public static int add(int a, int b, int c) {
        int sum = a + b+c;
        System.out.println("The Sum  of three  number is " + sum);
        return sum;
    }
    public static int sub(int a, int b, int c) {
        int sub = a -b-c;
        System.out.println("The Subtraction  of three  number is " + sub);
        return sub;
    }

    public static int mul(int a, int b, int c) {
        int mul = a * b * c;
        System.out.println("Multiplication is" + mul);
        return mul;
    }

    public static void main(String[] args) {
        add(10, 20, 30);
        mul(10, 20, 30);
        sub(10, 60, 90);
    }

}
