import java.util.Scanner;

public class ThrowCustomExc {
    public static void main(String[] args) {
     
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Your Age");
        int age = sc.nextInt();

        if(age >= 100){
            try{
                throw new myException("Age is To high Excception occurered");
            }catch(Exception e){
                System.out.println(e);
            }
        }

    }
}

class myException extends Exception{
     public  myException(String message)
    {
        super(message);
    }
}
