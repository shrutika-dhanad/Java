import java.util.Scanner;

public class MultiDimArr {

    public static void main(String[] args) {
        
        //  int arr [][]={
            
        //     {1,2,3,4},  //0th index
        //     {5,6,7},    //1st index
        //     {8,9,10,11}, //2nd index
        //  };
 
         Scanner sc = new Scanner(System.in);

        int twoDArr[][]= new int[3][3];
  //taking input
        for(int row=0; row<twoDArr.length; row++){
            for(int col=0; col< twoDArr[row].length; col++){
                    twoDArr[row][col]= sc.nextInt();

            }
        }
    //taking output
    for(int row=0; row<twoDArr.length; row++){
        for(int col=0; col< twoDArr[row].length; col++){
            System.out.print(twoDArr[row][col] + " ");
        }
        System.out.println();
    }


    int myArrTwo[][]={
        {1,2,3,4},
        {5,6},
        {9,6,3,8,7},
        {8,5},

    };
    for(int i=0; i<myArrTwo.length; i++){
        for(int j=0; j<myArrTwo[i].length; j++){
            System.out.print(myArrTwo[i][j] + " ");
        }
        System.out.println();
    }




    
    }
}
