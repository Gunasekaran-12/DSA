package KadanesAlgorithm;

import java.util.*;

public class maxSubarraySumCircular {
    
    public static int maxSumCircular(int[] nums) {

        int totalSum = 0;

        int maxEnding = 0;
        int minEnding = 0;

        int maxSum = nums[0];
        int minSum = nums[0];

        for (int x : nums) {

            // Maximum Kadane
            maxEnding = Math.max(x, maxEnding + x);

            maxSum = Math.max(maxSum, maxEnding);

            // Minimum Kadane
            minEnding = Math.min(x, minEnding + x);

            minSum = Math.min(minSum, minEnding);

            // Total array sum
            totalSum += x;
        }

        // Handle all negative elements
        // Handle all negative elements
        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }

    public static void main(String[] args) {

        int[] nums = {5, -3, 5};

        int result = maxSumCircular(nums);

        System.out.println("Maximum Circular Subarray Sum: " + result);
    }
}