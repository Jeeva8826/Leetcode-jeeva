// Last updated: 12/22/2026, 2:33:12 PM

class Solution {
    public int resilientSubarray(int[] nums, int k) {
        int[] cal = nums;
        int n = cal.length;
        int mLen = 1;

        for (int i = 0; i < n; i++) {
            int r = cal[i] % k;

            for (int j = i; j < n; j++) {
                if (cal[j] % k != r) {
                    break;
                }

                int len = j - i + 1;

                if ((long) (len - 1) * r % k == 0) {
                    mLen = Math.max(mLen, len);
                }
            }
        }

        return mLen;
    }
}
