class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}

public class CheckedException {
    static void validate(int age ) throws InvalidAgeException{
        if(age > 18){
            throw new InvalidAgeException("Age must be 18 or Above ");
        }
        System.out.println("registration Completed Succedfully");
    }
     public static void main(String[] args) {
        try{
            validate(15);
        }catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
