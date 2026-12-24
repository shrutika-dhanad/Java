public class BalanceAndAmountCalc {

    private double balance=2000;
     
    public  double getBalance(){
        return balance;

    }

    public  void deposite(double amount){
        if(amount > 0){
            balance=balance+ amount;
        }else{
            System.out.println("invalid Amount");
        }
    }

    public static void main(String[] args) {
        BalanceAndAmountCalc ba= new BalanceAndAmountCalc();
        ba.deposite(5000);
        System.out.println(ba.getBalance());
    }
    
}
