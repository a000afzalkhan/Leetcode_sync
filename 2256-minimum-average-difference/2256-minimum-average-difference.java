
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Step 1: Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;

        long minDifference = Long.MAX_VALUE;

        int answer = 0;

        // Step 2: Traverse array
        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            // Step 3: Calculate left average
            long leftAvg = leftSum / (i + 1);

            // Step 4: Calculate right sum
            long rightSum = totalSum - leftSum;

            long rightAvg = 0;

            // Step 5: Calculate right average
            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Step 6: Calculate difference
            long difference = Math.abs(leftAvg - rightAvg);

            // Step 7: Find minimum difference
            if (difference < minDifference) {

                minDifference = difference;

                answer = i;
            }
        }

        return answer;
    }
}
