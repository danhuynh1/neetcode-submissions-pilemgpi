class Solution {
public int[] maxSlidingWindow(int[] nums, int k) {
    //General Idea was slide the window and find the max
    int[] result = new int[nums.length - k + 1];

    //Actually, Using this structure, we can see what the max should be,
    Deque<Integer> deque = new LinkedList<>();

    int index = 0;

    for (int right = 0; right < nums.length; right++) {

        // Remove indexes that are outside the window
        while (!deque.isEmpty() && deque.peekFirst() < right - k + 1) {
            deque.removeFirst();
        }

        // Remove smaller values because they cannot be maximum
        while (!deque.isEmpty() && nums[deque.peekLast()] <= nums[right]) {
            deque.removeLast();
        }

        // Add current index
        deque.addLast(right);

        // Window reached size k
        if (right >= k - 1) {
            result[index++] = nums[deque.peekFirst()];
        }
    }

    return result;
}
}
