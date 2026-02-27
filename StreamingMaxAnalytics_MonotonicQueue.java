import java.util.*;

/**
 * Streaming Max Analytics
 *
 * Computes maximum value in every sliding window of size k.
 *
 * Time Complexity: O(N)
 * Each element is added and removed at most once.
 */
public class StreamingMaxAnalytics_MonotonicQueue {

    public int[] maxSlidingWindow(int[] nums, int k) {

        // Edge cases
        if (nums == null || nums.length == 0 || k <= 0)
            return new int[0];

        if (k > nums.length)
            k = nums.length;

        Deque<Integer> deque = new ArrayDeque<>();
        int[] result = new int[nums.length - k + 1];
        int index = 0;

        for (int i = 0; i < nums.length; i++) {

            // 1️⃣ Remove elements outside current window
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }

            // 2️⃣ Maintain decreasing order in deque
            while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[i]) {
                deque.pollLast();
            }

            // 3️⃣ Add current index
            deque.offerLast(i);

            // 4️⃣ Record max once first window is complete
            if (i >= k - 1) {
                result[index++] = nums[deque.peekFirst()];
            }
        }

        return result;
    }

    // Sample Test
    public static void main(String[] args) {

        StreamingMaxAnalytics_MonotonicQueue sm =
                new StreamingMaxAnalytics_MonotonicQueue();

        int[] nums = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] output = sm.maxSlidingWindow(nums, k);

        System.out.println("Sliding Window Maximums:");
        System.out.println(Arrays.toString(output));
    }
}