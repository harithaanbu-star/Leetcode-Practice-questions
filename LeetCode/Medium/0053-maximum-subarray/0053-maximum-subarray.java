class Solution {
    public int maxSubArray(int[] nums) {

        int maxsum = Integer.MIN_VALUE;
        int sum = 0;

        int st = 0;
        int start = 0;
        int end = 0;

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {

            if (sum == 0) {
                st = i;
            }

            sum += nums[i];

            if (sum > maxsum) {
                maxsum = sum;

                start = st;
                end = i;
            }

            if (sum < 0) {
                sum = 0;
            }
        }

        for (int i = start; i <= end; i++) {
            list.add(nums[i]);
        }

        System.out.println(list);

        return maxsum;
    }
}