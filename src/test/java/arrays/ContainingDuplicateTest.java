package arrays;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContainingDuplicateTest {

    @Test
    void containsDuplicate() {
        ContainingDuplicate containingDuplicate = new ContainingDuplicate();
        int[] nums = {1, 2, 3, 1};
        assertTrue(containingDuplicate.containsDuplicate(nums));

        nums = new int[]{1, 2, 3, 4};
        assertFalse(containingDuplicate.containsDuplicate(nums));

        nums = new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2};
        assertTrue(containingDuplicate.containsDuplicate(nums));
    }

}