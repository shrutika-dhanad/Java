public class MissingNumber {


    public int missingNum(int[] num){
        int XorSum=0;
        for(int n : num){
            XorSum= XorSum ^ n;
        }
        int n = num.length;
        for(int i=0; i<=n; i++){
            XorSum = XorSum ^ i;
        }
        return  XorSum;
    }

    public static void main(String[] args) {
        int num[] ={0,1,2,3,4,5,6,7,9,10};

        MissingNumber missNum = new MissingNumber();
        System.out.println(missNum.missingNum(num));
    }
    
}
