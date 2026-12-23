package arrays;

public class TrappingRainWater {
    public int trap(int[] height) {
        System.out.println("--------------------------");
        if (height.length == 0 || height.length == 1 || isDescending(height) || isAscending(height)) {
            return 0;
        }
        int trapUnits = 0;
        int surface = 0;
        int maxHeightByInterval = 0;
        int diff = 0;
        boolean isMarkerMoved;
        for (int marker = 0, i = 0, j = 1; i < height.length && j < height.length; i++, j++) {
            if (height[marker] > height[j]) {
                isMarkerMoved = false;
                if (height[j] > maxHeightByInterval) {
                    maxHeightByInterval = height[j];
                }
                surface += height[marker] - height[j];
            } else {
                marker = j;
                maxHeightByInterval = 0;
                isMarkerMoved = true;
                trapUnits += surface;
                surface = 0;
                diff = 0;
            }

            if (!isMarkerMoved) {
                if (height[j] > height[j - 1]) {
                    diff += height[j] - height[j - 1];
                }
                if (j == height.length - 1) {
                    trapUnits += diff;
                    if (height[j] == maxHeightByInterval) {
                        trapUnits += (maxHeightByInterval - height[j - 1]) * (j - marker - 1) - (height[j] - height[j - 1]);
                    }
                    System.out.printf("marker=%s ,j=%s ,maxHeightByInterval=%s ,surface=%s ,diff=%s -> trapUnits=%s%n", marker, j, maxHeightByInterval, surface, diff, trapUnits);
                }
            }
        }
        return trapUnits;
    }

    private boolean isDescending(int[] height) {
        for (int i = 0; i < height.length - 1; i++) {
            if (height[i] < height[i + 1]) {
                return false;
            }
        }
        return true;
    }

    private boolean isAscending(int[] height) {
        for (int i = 0; i < height.length - 1; i++) {
            if (height[i] > height[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
