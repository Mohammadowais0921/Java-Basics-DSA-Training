import java.util.*;
class OnlineShoppingArrayList {
    public static void main(String[] args) {
        List<String> products =new ArrayList<String>();
        products.add("Mobile");
        products.add("laptop");
        products.add("AC");
        products.add("Speakers");
        products.add("Mouse");
        products.remove("AC");
        products.remove(0);
        // System.out.println(products);
        System.out.println(products.size());
        System.out.println(products.isEmpty());
        for(String ele:products){
             System.out.println(ele);
        }
    }
}
