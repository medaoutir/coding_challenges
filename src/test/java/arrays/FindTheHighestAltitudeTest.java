package arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class FindTheHighestAltitudeTest {

    FindTheHighestAltitude findTheHighestAltitude = new FindTheHighestAltitude();

    @org.junit.jupiter.api.Test
    void findTheHighestAltitudeArrayTest() {
        int[] gains = {-5, 1, 5, 0, -7};
        assertEquals(gains,1);
        gains = new int[]{4, -3, 2, -1, -2};
        assertEquals(gains, 4);
        gains = new int[]{2, 2, -3, -1, 2, 1, -5};
        assertEquals(gains, 4);

        gains = new int[]{-838, -981, 750, 232, -960};
        assertEquals(gains, 0);
    }

    private void assertEquals(int[] nums, int expected) {
        int highestAttitude = findTheHighestAltitude.findTheHighestAltitudeFromArray(nums);
        assertThat(highestAttitude).isEqualTo(expected);
    }
}
