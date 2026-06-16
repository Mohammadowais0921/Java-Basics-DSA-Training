import java.util.Scanner;
class GradeSystem {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter the marks:");
    int x=sc.nextInt();
    if(x>=91 && x<=100){
        System.out.println("Grade O");
    }
    else if(x>=81 && x<90){
        System.out.println("Grade A+");
    }
    else if(x>=71 && x<80){
        System.out.println("Grade B+");
    }
    else if(x>=51 && x<60){
        System.out.println("Grade B");
    }
    else{
        System.out.println("Grade F");
    }

}}
