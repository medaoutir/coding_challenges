package arrays;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RotateArrayTest {

    RotateArray rotateArray = new RotateArray();

    @Test
    void rotateArrayTest() {
        int[] nums = {1, 2, 3, 4, 5, 6, 7};
        assertArraysEquals( nums, 3, 5, 6, 7, 1, 2, 3, 4);

        nums = new int[] {-1, -100, 3, 99};
        assertArraysEquals( nums, 2, 3, 99, -1, -100);

        nums = new int[] {1, 2, 3};
        assertArraysEquals( nums, 5, 2, 3, 1);
    }

    private void assertArraysEquals(int[] nums,int steps, int... expected) {
        int [] rotatedArray = rotateArray.rotate(nums, steps);
        assertThat(rotatedArray).containsExactly(expected);
    }
}
