public class MaxRangeElement {


    static int maxRange(int[] arr, int start, int end){
        int maxVal=arr[start];
            for(int i=0; i<arr.length; i++){
                  if(arr[i]>maxVal){
                    maxVal=arr[i];
                  }

            }
            return maxVal;
        
    }
    public static void main(String[] args) {
        int[] arr={1,5,2,463,88,63,9,6,3};
        System.out.println(maxRange(arr, 1 , 3));
    }
}