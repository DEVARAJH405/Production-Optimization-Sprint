import java.util.*;

/**
 * Range Performance Monitor
 *
 * Supports:
 * - update(index, value)
 * - queryMax(left, right)
 *
 * Time Complexity:
 * - Build: O(N)
 * - Update: O(log N)
 * - Query: O(log N)
 */
public class RangePerformanceMonitor {

    private int[] tree;
    private int n;

    public RangePerformanceMonitor(int[] prices) {
        n = prices.length;
        tree = new int[4 * n];
        build(prices, 0, 0, n - 1);
    }

    // Build segment tree
    private void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = Math.max(tree[2 * node + 1],
                tree[2 * node + 2]);
    }

    // Update stock price at index
    public void update(int index, int value) {
        updateUtil(0, 0, n - 1, index, value);
    }

    private void updateUtil(int node, int start, int end,
                            int index, int value) {

        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid)
            updateUtil(2 * node + 1, start, mid, index, value);
        else
            updateUtil(2 * node + 2, mid + 1, end, index, value);

        tree[node] = Math.max(tree[2 * node + 1],
                tree[2 * node + 2]);
    }

    // Query maximum in range [L, R]
    public int queryMax(int L, int R) {
        return queryUtil(0, 0, n - 1, L, R);
    }

    private int queryUtil(int node, int start, int end,
                          int L, int R) {

        // No overlap
        if (R < start || L > end)
            return Integer.MIN_VALUE;

        // Complete overlap
        if (L <= start && end <= R)
            return tree[node];

        // Partial overlap
        int mid = (start + end) / 2;

        int leftMax = queryUtil(2 * node + 1, start, mid, L, R);
        int rightMax = queryUtil(2 * node + 2, mid + 1, end, L, R);

        return Math.max(leftMax, rightMax);
    }

    // Sample Test
    public static void main(String[] args) {

        int[] prices = {100, 80, 120, 90, 150, 110};

        RangePerformanceMonitor monitor =
                new RangePerformanceMonitor(prices);

        System.out.println("Max between [1, 4]: "
                + monitor.queryMax(1, 4)); // Expect 150

        monitor.update(3, 200);

        System.out.println("After update:");
        System.out.println("Max between [1, 4]: "
                + monitor.queryMax(1, 4)); // Expect 200
    }
}