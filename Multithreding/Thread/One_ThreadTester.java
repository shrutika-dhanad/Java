class ThreadOne extends  Thread{
     
    public void run(){
    for(int i=0; i<5; i++){
        System.out.println("inside thread one " + i);
    }
}

}


public class One_ThreadTester{
    public static void main(String[] args) {
    System.out.println("Main is Starting");

        Thread  thread1 = new ThreadOne();
        thread1.start();
    System.out.println("Main is Existing ");

    }
}