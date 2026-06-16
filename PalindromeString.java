class PalindromeString {
 public static void main(String[] args) {
    String name="malayalam";
    String rev="";
    for(int i=name.length()-1;i>=0;i--){
        
        rev=rev+name.charAt(i);
if(rev.equals(name)){
    System.out.println("The String "+name+" is a palindrome");
    }
    else{
        System.out.println("The String" +name+" is not a palindrome");
    }
    // System.out.println(rev);
 }    
}
}