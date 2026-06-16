import java.util.*;

public class Map {
    public static void main(String[] args) {
        HashMap<String, Integer> menu = new HashMap<>();
        menu.put("biryani", 450);
        menu.put("straters", 500);
        menu.put("butter chicken", 399);
        menu.put("juicy mandi", 450);
        System.out.println(menu);
        System.out.println(menu.containsKey("butter chicken"));
    }
}
// import java.util.*;

// public class Map {
//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         HashMap<String, Integer> menu = new HashMap<>();

//         menu.put("biryani", 450);
//         menu.put("starters", 500);
//         menu.put("butter chicken", 399);
//         menu.put("juicy mandi", 450);

//         int totalBill = 0;

//         while(true) {

//             System.out.println("Menu: " + menu);

//             System.out.print("Enter item name: ");
//             String item = sc.nextLine();

//             if(menu.containsKey(item)) {

//                 totalBill += menu.get(item);

//                 System.out.println(item + " added to bill.");
//             }
//             else {

//                 System.out.println("Item not available.");
//             }

//             System.out.print("Do you want another item? (yes/no): ");
//             String choice = sc.nextLine();

//             if(choice.equals("no")) {
//                 break;
//             }
//         }

//         System.out.println("Total Bill Amount: ₹" + totalBill);
//     }
// }