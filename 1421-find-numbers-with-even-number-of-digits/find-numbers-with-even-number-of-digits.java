class Solution {
    public int findNumbers(int[] nums) {
        int count2 = 0;

        for (int i = 0; i < nums.length; i++) {
            int first = nums[i];
            int count = 0;

            while (first != 0) {
                first = first / 10;
                count++;
            }

            if (count % 2 == 0) {
                count2++;
            }
        }

        return count2;
    }
}