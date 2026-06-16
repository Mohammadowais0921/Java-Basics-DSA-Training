public class IdentifyNosfromStringandaddnos {
    public static void main(String[] args) {
        String s="a1s2c5d8";
        char[] ch=s.toCharArray();
        int sum=0;
        for(char c:ch){
            if(c>='0' && c<='9'){
                sum=sum+(int)c-'0';
            }
        }
        System.out.println("Sum of digits: " + sum);
    }
}
