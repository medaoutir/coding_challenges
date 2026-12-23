package arrays;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class TrappingRainWaterTest {

    private final TrappingRainWater trappingRainWater = new TrappingRainWater();

    @Test
    public void should_trap_rain_for_a_given_height_arrays() {
        var heights = new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        assertEquals(heights, 6);
        heights = new int[]{4, 2, 0, 3, 2, 5};
        assertEquals(heights, 9);
        heights = new int[]{3, 2, 1};
        assertEquals(heights, 0);
        heights = new int[]{5, 4, 3, 2, 1};
        assertEquals(heights, 0);
        heights = new int[]{6, 4, 2, 0, 3, 2, 0, 3, 1, 4, 5, 3, 2, 7, 5, 3, 0, 1, 2, 1, 3, 4, 6, 8, 1, 3};
        assertEquals(heights, 83);
        heights = new int[]{0, 7, 1, 4, 6};
        assertEquals(heights, 7);
        heights = new int[]{9, 6, 8, 8, 5, 6, 3};
        assertEquals(heights, 3);
    }

    private void assertEquals(int[] nums, int expected) {
        int highestAttitude = trappingRainWater.trap(nums);
        assertThat(highestAttitude).isEqualTo(expected);
    }
}
