
import java.util.*;
class SeperateOddArrayElements {
    public static void main(String[] args) {
        int[] arr={4,13,7,18,22,39,89,56};
        ArrayList<Integer> odd_lis=new ArrayList<>();
        ArrayList<Integer> even_lis=new ArrayList<>();
      for(int ele:arr){
          if(ele%2==0){
             even_lis.add(ele);
            }
            else{
                odd_lis.add(ele);
      }
    }
    System.out.println("Even numbers: " + even_lis);
      System.out.println("Odd numbers: " + odd_lis);

}
}