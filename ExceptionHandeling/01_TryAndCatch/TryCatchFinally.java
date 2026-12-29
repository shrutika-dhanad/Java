public class TryCatchFinally {
    
    public static void main(String[] args) {
        
        int arr[] = new int[5];

        System.out.println("hello Guys");

        try{
            System.out.println(arr[8]);

        // }catch(Exception e){
        //     System.out.println("Exceptions Handelled");
        // }
        // finally{
        //     System.out.println("I Will Run Always..");
        // }
    }finally{
        System.out.println("I am Also write with try block without catch");
    }
    // }finally{
    //     System.out.println("I am written only once ");
    // }
}
}
