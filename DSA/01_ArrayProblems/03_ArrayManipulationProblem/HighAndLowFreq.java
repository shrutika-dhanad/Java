import java.util.HashMap;

public class HighAndLowFreq {


    static  int[] highAndLowFreqElement(int arr[]){
   
        HashMap<Integer, Integer> freq = new HashMap<>();
        
          
         for(int num : arr){
        freq.put(num, freq.getOrDefault(num, 0)+ 1);

         }
         int highestFreq= 1;
         int highestNum=1;
         for(int key : freq.keySet()){
            int currentKey = key;
            int currentFreq =  freq.get(key);
            if(currentFreq >= highestFreq){
                highestFreq= currentFreq;
                highestNum = currentKey;

            }
         }
         int lowestFreq= Integer.MAX_VALUE;
          int lowestNum = 1;
           for(int key: freq.keySet()){
           int currentKey= key;
           int currentFreq=freq.get(key);
   
           if(currentFreq <= lowestFreq){
            lowestFreq = currentFreq;
            lowestNum= currentKey;

           }
           }
           int ans[] ={highestNum, lowestNum};
           return ans;


    }
    public static void main(String[] args) {
        int arr[] = {1,2,2,3,4,5,6,9,9,9,9,9,9,1,2,};
         int ans[] = highAndLowFreqElement(arr);
         System.out.println("highest Frequency : " + arr[0]);
         System.out.println("lowest Frequency : " + arr[1]);

    }
    
}
