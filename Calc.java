 import java.util.Scanner;
 class Calc {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
         System.out.print("Enter the operator:");
        char op=sc.next().charAt(0);
        System.out.println("Enter the two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(op=='+'){
             System.out.println(a+b);
        }
        else if(op=='-'){
            System.out.println(a-b);
        }
        else if(op=='*'){
              System.out.println(a*b);
        }
        else if(op=='/'){
            System.out.println(a/b);
        }
        else {
             System.out.println("Invalid Operator");
        }
    }
}
