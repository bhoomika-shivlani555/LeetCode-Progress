
class Solution {
    public int solve(int idx, int end, int nums[], int memo[]) {
        if(idx > end)
            return 0;

        if(memo[idx] != -1)
            return memo[idx];

        int take = nums[idx] + solve(idx + 2, end, nums, memo);
        int nottake = solve(idx + 1, end, nums, memo);

        return memo[idx] = Math.max(take, nottake);
    }

    public int rob(int[] nums) {
        int n = nums.length;
        if(n == 1)
            return nums[0];

        int memo1[] = new int[n];
        int memo2[] = new int[n];

        Arrays.fill(memo1, -1);
        Arrays.fill(memo2, -1);

        int case1 = solve(0, n-2, nums, memo1);
        int case2 = solve(1, n-1, nums, memo2);

        return Math.max(case1, case2);
    }
}
