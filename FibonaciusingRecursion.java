public class FibonaciusingRecursion {
  public static int Fibo(int n){
    if(n==0 || n==1){
         return n;
    }
    else{
         return Fibo(n-2)+Fibo(n-1);
    }
  }
  public static void main(String[] args) {
    System.out.println(Fibo(5));
  }
}
