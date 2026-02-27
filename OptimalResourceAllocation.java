import java.util.*;

/**
 * Optimal Resource Allocation
 *
 * Assign N workers to N tasks with minimum cost.
 *
 * Uses Bitmask Dynamic Programming.
 *
 * Time Complexity: O(2^N × N)
 * Space Complexity: O(2^N)
 */
public class OptimalResourceAllocation {

    public int minCost(int[][] cost) {

        int n = cost.length;

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];

        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0; // No workers assigned → cost = 0

        for (int mask = 0; mask < totalMasks; mask++) {

            int task = Integer.bitCount(mask); // Next task index

            for (int worker = 0; worker < n; worker++) {

                // If worker not assigned yet
                if ((mask & (1 << worker)) == 0) {

                    int newMask = mask | (1 << worker);

                    dp[newMask] = Math.min(
                            dp[newMask],
                            dp[mask] + cost[worker][task]
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }

    // Sample Test
    public static void main(String[] args) {

        int[][] cost = {
                {9, 2, 7},
                {6, 4, 3},
                {5, 8, 1}
        };

        OptimalResourceAllocation solver =
                new OptimalResourceAllocation();

        int result = solver.minCost(cost);

        System.out.println("Minimum Assignment Cost: " + result);
    }
}