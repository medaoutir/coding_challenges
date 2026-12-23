package arrays;

import java.util.*;
import java.util.stream.Collectors;

public class ContainingDuplicate {
    public boolean containsDuplicate(int[] nums) {
        List<Integer> numsList = Arrays.stream(nums).boxed().toList();
        Set<Integer> numsSet = Arrays.stream(nums).boxed().collect(Collectors.toSet());
        return  numsList.size() != numsSet.size();
    }
}
