package arrays;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class RunningSumTest {

    @Test
    void runningSum() {
        int[] nums = {1, 2, 3, 4};
        assertArraysEquals( nums, 1, 3, 6, 10);
        nums = new int[]{2, 3, 5, 1, 6};
        assertArraysEquals(nums, 2, 5, 10, 11, 17);

    }

    private static void assertArraysEquals(int[] nums, int... expected) {
        RunningSum runningSum = new RunningSum();
        assertThat(runningSum.runningSum(nums)).containsExactly(expected);
    }

}
