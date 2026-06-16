import java.util.*;

class MapAssignment {
    public static void main(String[] args) {
        HashMap<String, Integer> menu = new HashMap<>();
        menu.put("biryani", 450);
        menu.put("starters", 500);
        menu.put("butter chicken", 399);
        menu.put("juicy mandi", 450);
        System.out.println("Welcome To Restaurant !!!");
        System.out.println("The Menu is :" + menu);
        Scanner sc = new Scanner(System.in);
        int bill = 0;
    

        while (true) {

            System.out.print("What you want to order??: ");
            String item = sc.nextLine();
            if (menu.containsKey(item)) {
                bill = bill + menu.get(item);
                System.out.println("Item added to bill" );
            }

            else {
                System.out.println("Item not available");
            }
            System.out.println("Do you want to order more??(yes/no)");
            String choice = sc.nextLine();
            if (choice.equals("yes")) {
                bill = bill + menu.get(item);
            } else {
                double gst=bill*0.10;
                double finalbill=gst+bill;
                System.out.println("The GST is:"+gst);
                System.out.println("The Total final bill is:" + finalbill);
                break;
                
            }
        }
    

    }
}