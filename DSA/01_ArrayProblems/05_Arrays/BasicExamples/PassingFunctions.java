import java.util.Arrays;

public class PassingFunctions {
    public static void main(String[] args) {
        int num[] ={10,20,30};
        changeArray(num);
        System.out.println(Arrays.toString(num));

    }
    static void changeArray(int[] arr){
        arr[0]=99;

    }

}
