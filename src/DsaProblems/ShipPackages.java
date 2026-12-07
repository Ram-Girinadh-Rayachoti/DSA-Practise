package DsaProblems;

public class ShipPackages {

    public static void main(String[] args) {

        int[] weights1 = {1,2,3,4,5,6,7,8,9,10};
        int[] weights2 = {3,2,2,4,1,4};

        System.out.println(shipWithinDays(weights1, 5)); // 15
        System.out.println(shipWithinDays(weights2, 3)); // 6
    }

    private static int shipWithinDays(int[] weights, int days) {

        int low = 0;
        int high = 0;

        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (canShip(weights, days, mid)) {

                // Capacity works. Try a smaller capacity.
                high = mid;

            } else {

                // Capacity is insufficient. Try a larger one.
                low = mid + 1;
            }
        }

        return low;
    }

    private static boolean canShip(
            int[] weights, int days, int capacity) {

        int requiredDays = 1;
        int currentLoad = 0;

        for (int weight : weights) {

            if (currentLoad + weight > capacity) {
                requiredDays++;
                currentLoad = 0;
            }

            currentLoad += weight;
        }

        return requiredDays <= days;
    }
}
