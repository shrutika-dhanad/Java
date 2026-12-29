class InsufficientBalanceException extends RuntimeException{
    public InsufficientBalanceException(String msg){
        super(msg);
    }
}
public class UnCheckedException {
     static void withdraw(int amount, int balance){
        if(amount > balance){
            throw new InsufficientBalanceException("inSufficient Balance");
        }
        System.out.println("Withdrawal successfulll");
    }
    public static void main(String[] args) {
        try{
            withdraw(7000, 5000);

        }catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
