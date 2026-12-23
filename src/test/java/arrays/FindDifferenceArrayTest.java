package arrays;

import static org.assertj.core.api.Assertions.assertThat;

class FindDifferenceArrayTest {

    FindDifferenceArray findDifferenceArray = new FindDifferenceArray();

    @org.junit.jupiter.api.Test
    void findDifferenceArray() {
        int[] nums = {2, 5, 1, 6, 1};
        assertArraysEquals(nums,13, 6, 0, 7, 14 );

        nums = new int[]{3, 3, 3};
        assertArraysEquals(nums,6, 0, 6);

        nums = new int[]{1, 2, 3, 4, 5};
        assertArraysEquals(nums,14, 11, 6, 1, 10);
    }

    private void assertArraysEquals(int[] nums, int... expected) {
        int [] diffArray = findDifferenceArray.findDifferenceArray(nums);
        assertThat(diffArray).containsExactly(expected);
    }

}