package arrays;

public class RunningSum {

    public int[] runningSum(int[] nums) {
        int[] result = new int[nums.length];
        // TODO: Write your code here
        result[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            result[i] = nums[i] + result[i-1];
        }
        return result;
    }
}
