package arrays;

public class FindTheHighestAltitude {


    public int findTheHighestAltitudeFromArray(int[] nums) {

        int highestAltitude = 0;
        int altitude = 0;
        for (int i = 0; i < nums.length; i++) {
            altitude += nums[i];
            if (altitude > highestAltitude) {
                highestAltitude = altitude;
            }
        }
        return highestAltitude;
    }
}
