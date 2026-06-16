import java.util.Scanner;
class PlayFootball {
    public static void main(String[] args) {  
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Temperature");
        String  temp=sc.next();
        if(temp.equals("High")){
            System.out.print("Dont play");
        }
        else if(temp.equals("medium")){
            System.out.println("Is it cloudy?");
            String cloudy=sc.next();
            if(cloudy.equals("yes"))
             System.out.print("Can Play");
            else{
                 System.out.println("Dont play");

            }
        }
        else if(temp.equals("low")){
            System.out.println("Is It Rainy??");
             String rainy=sc.next();
             if(rainy.equals("Yes")){
                System.out.println("Dont Play");
             }
             else{
                 System.out.println("Can Play");
             }
        }
    }
}
