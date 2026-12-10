
public class ZeroAndOneSwap {

    public int[] sortZeroAndOne(int nums[]) {

        int i = 0;
        int j = nums.length - 1;

        while (i < j) {

            if (nums[i] == 0) {
                i++;
            }
            else if (nums[j] == 1) {
                j--;
            }
            else {
                // Swap
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;

                i++;
                j--;
            }
        }

        return nums;
    }

    public static void main(String[] args) {

        int nums[] = {1, 0, 1, 0, 0, 1, 0, 0};

        ZeroAndOneSwap obj = new ZeroAndOneSwap();

        int ans[] = obj.sortZeroAndOne(nums);

        for (int x : ans) {
            System.out.print(x + " ");
        }
    }
}
