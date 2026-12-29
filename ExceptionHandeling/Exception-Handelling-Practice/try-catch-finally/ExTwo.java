
public class ExTwo {

    public static void main(String[] args) {
        // int arr[] = new int[1];
        // try{

        // System.out.println(arr[3]);
        // int a=10;
        // int b=0;
        // int result= a/b;

        // }catch(Exception e){
        // System.out.println(e);
        // }

        // *************************************** */
        try {
            System.out.println("Outer try block started");

            try {
                int a = 10 / 0;

            } catch (ArithmeticException e) {
                System.out.println("inner catch Exceuted");
            }
            System.out.println("Outer try Continued ");

        } catch (Exception e) {
            System.out.println("Outer catch block");
        }
        System.out.println("Program Compeltd ");

        // Inncer catch Does not handle the catch

        try {
            System.out.println("outer Try block Now Started ");

            try {
                int arr[] = { 10, 20, 30, 40 };

                System.out.println(arr[8]);
            } catch (ArithmeticException e) {
                System.out.println("Innter catch Block");
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch  Block : ArrayIndexOutOFBound Exception OCuured in inner try ");
        } finally {
            System.out.println("Always Runs");
        }

        // Multiple exception in One catch Block

        try {
            int m = 100 / 0;
        

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException | NullPointerException e) {
            System.out.println(e);
        }

    }
}
