package arrays;

public class RotateArray {
    public int[] rotate(int[] nums, int k) {
        int [] rotatedArray = new int[nums.length];
        int length = nums.length;
        int shift = k % length;
        for (int i = 0; i < length; i++) {
            if (i + shift <= length -1){
                rotatedArray[i+shift] = nums[i];
            } else {
                rotatedArray[i-length+shift] = nums[i];
            }
        }
        return rotatedArray;
    }
}
