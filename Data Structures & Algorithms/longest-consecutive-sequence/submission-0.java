class Solution {
    public int longestConsecutive(int[] nums) {
        java.util.HashSet<Integer> numbers = new java.util.HashSet<>();

        for (int num : nums) {
            numbers.add(num);
        }

        int longest = 0;

        for (int num : numbers) {
            // A sequence starts here if the previous number is missing.
            if (!numbers.contains(num - 1)) {
                int current = num;
                int length = 1;

                while (numbers.contains(current + 1)) {
                    current++;
                    length++;
                }

                longest = Math.max(longest, length);
            }
        }

        return longest;
    }
}