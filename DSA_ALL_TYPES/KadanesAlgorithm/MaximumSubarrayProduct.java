package KadanesAlgorithm;

import java.util.*;
public class MaximumSubarrayProduct {
    
    public static int maxProduct(int[] nums) {

        int maxi = nums[0];
        int mini = nums[0];

        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int x = nums[i];

            int tempMax = Math.max(x,
                    Math.max(maxi * x, mini * x));

            int tempMin = Math.min(x,
                    Math.min(maxi * x, mini * x));

            maxi = tempMax;
            mini = tempMin;

            ans = Math.max(ans, maxi);
        }

        return ans;
    }

    public static void main(String[] args) {

        int[] nums = {-2, 3, -4};

        int result = maxProduct(nums);

        System.out.println("Maximum Product: " + result);
    }
}