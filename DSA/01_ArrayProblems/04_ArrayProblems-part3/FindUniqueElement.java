public class FindUniqueElement {

    public int findUniqueElement(int nums[]){
        int xorNum=0;
        for(int n : nums){
            xorNum= xorNum ^ n;

        }
        return xorNum;
        
    }
    public static void main(String[] args) {
        int nums[] ={1,2,2,4,4,5,5,3,3};
       
        FindUniqueElement obj = new FindUniqueElement();
        System.out.println(obj.findUniqueElement(nums));
    }
}