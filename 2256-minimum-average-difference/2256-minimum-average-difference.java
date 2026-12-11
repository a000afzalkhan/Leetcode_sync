class Solution {
    public int minimumAverageDifference(int[] nums) {
        if (nums.length == 0 || nums.length == 1) {
            return 0;
        }

        long[] prefixSums = new long[nums.length];
        long[] suffixSums = new long[nums.length];
        long[] differences = new long[nums.length];

        prefixSums[0] = nums[0];
        suffixSums[nums.length - 1] = nums[nums.length - 1];
        
        for (int i = 1; i < nums.length; i++) {
            prefixSums[i] = nums[i] + prefixSums[i - 1];
        }

        for (int i = nums.length - 2; i >= 0; i--) {
            suffixSums[i] = nums[i] + suffixSums[i + 1];
        }

        for (int i = 0; i < nums.length - 1; i ++) {
            differences[i] = Math.abs(prefixSums[i] / (i + 1) - suffixSums[i + 1] / (nums.length - i - 1));
        }

        differences[nums.length - 1] = Math.abs(prefixSums[nums.length - 1] / (nums.length));

        int min = 0;
        for (int i = 1; i < nums.length; i++) {
            if (differences[i] < differences[min]) {
                min = i;
            }
        }
        return min;
    }
}