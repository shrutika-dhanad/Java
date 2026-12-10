// import java.util.HashMap;

// public class ModeOfarrElements {
//     static int getMode(int arr[])
// {

//     HashMap<Integer, Integer> freq = new HashMap<>();

//      for(int num : arr){
//         freq.put(num,  freq.getOrDefault(num , 0) +1 );

//      }
//      int maxFreq=-1;
//      int maxFreqKey= -1;
//      for(int key : freq.keySet()){
//         int currentKey= key ;
//         int currentKeyFreq= freq.get(key);
//         if(currentKeyFreq >= maxFreq){

//          maxFreq= currentKeyFreq;
//          maxFreqKey= currentKey;

//         }
//      }

//   return maxFreqKey;

// }    
//     public static void main(String[] args) {
//     int arr[] ={1,1,1,1,2,2,2,2,2,2,2,2,2,2,2,3,3,4,4,5,9,2,2,3,5};
//     int ans = getMode(arr);

//     System.out.println("max frrquency is : " + ans);
//     }

// }

import java.util.HashMap;

public class ModeOfarrElements {

    static int getMode(int arr[]) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for (int num : arr) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }
        int maximumFreq = 0;
        int maximumFreqKey = 0;

        for (int key : freq.keySet()) {
            int cuurentKey = key;
            int currentkeyFreq = freq.get(key);
            if (cuurentKey >= maximumFreq) {
                maximumFreq = currentkeyFreq;
                maximumFreqKey= cuurentKey;

            }

        }
        return maximumFreqKey;

    }

    public static void main(String[] args) {

        int arr[] = { 1, 2, 1, 2, 1, 3, 5, 3, 3, 3, 3, 4, 6, 5, 7, 7, 7, 7, 7, 7, 7, 7, 7 };

        int ans = getMode(arr);
        System.out.println(ans);

    }

}