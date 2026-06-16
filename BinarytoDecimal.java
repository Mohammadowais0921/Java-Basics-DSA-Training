public class BinarytoDecimal {
    public static int bintodec(int n){
        int dec=0;
        int p=1;
        while(n>0){
             int r=n%10;
             dec=dec+r*p;
             p=p*2;
             n=n/10;
  
            }
               return dec;
        }
        public static void main(String[] args) {
            System.out.println(bintodec(1111));
            System.out.println(bintodec(101));
        }
}
