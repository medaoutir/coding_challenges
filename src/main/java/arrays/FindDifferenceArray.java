package arrays;

import java.util.Arrays;
import java.util.List;

public class FindDifferenceArray {

    public int[] findDifferenceArray(int[] nums) {
        int n = nums.length;
        List<Integer> numList = Arrays.stream(nums).boxed().toList();
        int[] differenceArray = new int[n];
        int leftI = 0;
        int rightI = 0;
        for (int i = 0; i < n; i++) {
            if (i != 0) {
                leftI = numList.subList(0, i).stream().mapToInt(Integer::intValue).sum();
            }
            if (i < n-1) {
                rightI = numList.subList(i + 1, n).stream().mapToInt(Integer::intValue).sum();
            }

            if (i == n-1) {
                rightI = 0;
            }
            differenceArray[i] = Math.abs(leftI - rightI);
        }
        return differenceArray;
    }
}
