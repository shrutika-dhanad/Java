public class Three{
    public static void main(String[] args) {
    //     int[] arr = new int[5];
  
    //     System.out.println("Hello guys");
    //     try{

    //          int a=10/0;

    //     System.out.println(arr[8]);
  
    //     // int a= 10/0;  //the compiler coudnt read this line it only assume 1st error 
    //     //  for printing / show this error we use the another catch block
    //     // System.out.println(a);
    //     }catch(ArrayIndexOutOfBoundsException e){
    //       System.out.println("tried to access the Out of indext element ");

    //     }catch(ArithmeticException e){
    //         System.out.println(e.getMessage());
    //         System.out.println(e.toString());


        
    //     }
    //   System.out.println("Bye Guys");
    
         int[] arr = new int[5];
  
       System.out.println("Hello guys");
       try{
        int a=10/0;
        System.out.println(arr[8]);

    //    }catch(ArrayIndexOutOfBoundsException  | ArithmeticException | NullPointerException e){
    //        System.out.println("Handelling the Exception...");
    //    }
       }catch(Exception e){  //Konttya hi type cha exception Ala tr handle krun ghya - Exception
                              //handel the All  types Exception.
        System.out.println("All exception Handelled");
       }

}
}