// Last updated: 12/22/2026, 2:33:03 PM

class Solution {
    public int[] maxProductPair(int[] nums, int target) {
        int maxP = Integer.MIN_VALUE;
        int[] r = {-1, -1};

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (i != j &&
                    nums[i] + nums[j] == target &&
                    nums[i] > nums[j]) {

                    int p = nums[i] * nums[j];

                    if (p > maxP) {
                        maxP = p;
                        r[0] = i;
                        r[1] = j;
                    }
                }
            }
        }

        return r;
    }
}
