

public class ExmapleOne {
     public static void main(String[] args) {
        int arr[]= new int[5];
        try{
           System.out.println(arr[6]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Error Occured..");

        }finally{
            System.out.println("I am Always Run");
        }
     }
}
