class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        java.util.HashMap<Integer, Integer> counts = new java.util.HashMap<>();

        for (int num : nums) {
            int count = counts.getOrDefault(num, 0);
            counts.put(num, count + 1);
        }

        java.util.List<java.util.List<Integer>> buckets = new java.util.ArrayList<>();

        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new java.util.ArrayList<>());
        }

        for (int num : counts.keySet()) {
            int frequency = counts.get(num);
            buckets.get(frequency).add(num);
        }

        int[] result = new int[k];
        int index = 0;

        for (int frequency = nums.length; frequency >= 1; frequency--) {
            for (int num : buckets.get(frequency)) {
                result[index] = num;
                index++;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}