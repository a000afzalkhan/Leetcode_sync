class Solution {

    public List<List<Integer>> combinationSum(
        int[] candidates, int target) {

        List<List<Integer>> result = new ArrayList<>();

        List<Integer> current = new ArrayList<>();

        solve(candidates, target, 0, current, result);

        return result;
    }

    public void solve(
        int[] candidates,
        int target,
        int index,
        List<Integer> current,
        List<List<Integer>> result
    ) {

        // Base case 1
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Base case 2
        if (target < 0) {
            return;
        }

        // Try every candidate from current index
        for (int i = index; i < candidates.length; i++) {

            current.add(candidates[i]);

            // Same number can be reused
            solve(
                candidates,
                target - candidates[i],
                i,
                current,
                result
            );

            // Backtracking
            current.remove(current.size() - 1);
        }
    }
}