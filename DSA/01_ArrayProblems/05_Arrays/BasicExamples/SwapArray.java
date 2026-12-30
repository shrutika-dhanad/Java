import java.util.Arrays;
public class SwapArray {

    static void swap(int[] arr , int index1, int index2){
        int temp=arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp; 
    }
    public static void main(String[] args) {
        int[] arr={1,3,5,67,88,9};

        swap(arr, 1, 5);
        System.out.println(Arrays.toString(arr));
    }
}
