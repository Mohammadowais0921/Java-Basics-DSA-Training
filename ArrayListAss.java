// import java.util.*;

// class ArrayListAss {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Enter a new item");
//         String item=sc.nextLine();
//         List<String> products=new ArrayList<String>();
//         products.add("Mobile");
//         products.add("Laptop");
//         products.add("AC");
//         for(String ele :products){
//              if(ele.equals(item)){
//                  System.out.println("Already exists");
//                  products.add(item);
//              }
//              else{
//                 products.add(item);
//              }
//         }
//     }
      
// }

// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// public class ArrayListAss {

//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         System.out.println("Entera  new item");
//         String newItem=sc.nextLine();
//         List<String> products =new ArrayList<String>();
//         products.add("AC");
//         products.add("Laptop");
//         products.add("Mouse");
//         if(products.contains(newItem)){
//              System.out.println("Already exists");
//         }
//         else{
//              products.add(newItem);
//              System.out.println("Item added succesfully");
//              System.out.println(products);
//         }
//     }
// }
import java.util.*;
class ArrayListAss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> products = new ArrayList<>();
        products.add("Mobile");
        products.add("Laptop");
        products.add("AC");
        System.out.println("Enter a new item:");
        String item = sc.nextLine();
        boolean found = false;
        for(String ele : products) {
            if(item.equals(ele)) {
                found = true;
              
            }
        }
        if(found==true) {
            System.out.println("Already exists");
        }
        else {
            products.add(item);
            System.out.println("Item added");
        }
        System.out.println(products);
    }
}