
import java.util.Arrays;

public class RemoveElement {

    public int removeElement(int[] nums, int val) {
        int k = 0;                       // next position to keep
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {        // keep only elements not equal to val
                nums[k] = nums[i];
                k++;
            }
        }
        return k;                         // number of kept elements
    }

    public static void main(String[] args) {
        RemoveElement re = new RemoveElement();
        int[] nums = {3, 2, 2, 3};
        int val = 3;

        int k = re.removeElement(nums, val);
        System.out.println("k = " + k);
        System.out.println("Array after removal: " + Arrays.toString(nums));
    }
}
