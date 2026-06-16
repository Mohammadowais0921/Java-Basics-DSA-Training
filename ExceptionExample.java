class ExceptionExample {
    public static void main(String[] args) {
        // int a=10;
        // int b=0;
        // System.out.println(a/b);
        // System.out.println("bye");

        // System.out.println("Hi");
        // int a = 10;
        // int b = 0;
        // try {
        //     System.out.println(a / b);
        // } catch (ArithmeticException ae) {
        //     System.out.println("Cannot divide by zero Error!!!"+ae);

        // } finally {
        //     System.out.println("Bye");
        // }
        // String s=null;
        // System.out.println(s.length());
        // String s="bits";
        // try{
        //      System.out.println(s.length());
        // }
        // catch(Exception e){
        //     System.out.println(e+"Exception occured");
        // }
        // finally{
        //      System.out.println("Today is monday");
        // }
        int[] arr={10,20,30,40,50,70};
        try {
            System.out.println(arr[6]);
        } catch (Exception e) {
            // TODO: handle exception
             System.out.println("Exception occured"+e);
        }
        finally{
             System.out.println("Exit");
        }
    }
}
