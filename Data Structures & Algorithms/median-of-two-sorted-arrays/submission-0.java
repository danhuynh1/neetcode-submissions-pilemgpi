class Solution {
/**
 * Finds the median of two sorted arrays in O(log(min(n, m))) time.
 * Uses binary search on the smaller array to partition both arrays
 * such that all elements on the left are less than or equal to those on the right.
 *
 * @param nums1 First sorted array.
 * @param nums2 Second sorted array.
 * @return The median of the two arrays as a double.
 */
public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    // Ensure nums1 is the smaller array to keep binary search efficient
    if (nums1.length > nums2.length) {
        return findMedianSortedArrays(nums2, nums1);
    }

    int x = nums1.length;
    int y = nums2.length;
    int total = x + y;
    
    // Half represents the number of elements that should be on the left side
    int half = (total + 1) / 2;

    int leftPointer = 0;
    int rightPointer = x;

    // Binary search on the smaller array (nums1)
    while (leftPointer <= rightPointer) {
        // Partition index for nums1
        int partitionX = (leftPointer + rightPointer) / 2;
        
        // Partition index for nums2 to make sure left + right = half
        int partitionY = half - partitionX;

        // Elements just to the left and right of the partition in nums1
        int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1[partitionX - 1];
        int minRightX = (partitionX == x) ? Integer.MAX_VALUE : nums1[partitionX];

        // Elements just to the left and right of the partition in nums2
        int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2[partitionY - 1];
        int minRightY = (partitionY == y) ? Integer.MAX_VALUE : nums2[partitionY];

        // Check if partition is correct: all left elements <= all right elements
        if (maxLeftX <= minRightY && maxLeftY <= minRightX) {
            // Even total length: return average of two middle values
            if (total % 2 == 0) {
                return (Math.max(maxLeftX, maxLeftY) + Math.min(minRightX, minRightY)) / 2.0;
            } else {
                // Odd total length: return the larger of the two left values
                return Math.max(maxLeftX, maxLeftY);
            }
        } else if (maxLeftX > minRightY) {
            // Move search window left in nums1
            rightPointer = partitionX - 1;
        } else {
            // Move search window right in nums1
            leftPointer = partitionX + 1;
        }
    }

    // This line should never be reached with valid sorted input
    return -1;
}
}
