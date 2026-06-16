public class InvalidAgeException extends Exception{
   public InvalidAgeException(String msg){
     super(msg);
   }
}
class VotingSystem{
     public void checkAge(int age) throws InvalidAgeException{
        if(age<18){
             throw new InvalidAgeException("Invalid");
        }
        else{
             
        }
     }
}


class Userdefinedexception1 {
     public static void main(String args[]){
        VotingSystem vsobj=new VotingSystem();
        try{
        vsobj.checkAge(3);
        }
        catch(InvalidAgeException e){
            System.out.println("Invalid not eligable!!");
        }
        finally{
            System.out.println("Thank you!!");
        }
     }
}
