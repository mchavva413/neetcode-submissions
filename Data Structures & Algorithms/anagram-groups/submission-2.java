class Solution {
    public java.util.List<java.util.List<String>> groupAnagrams(String[] strs) {
        java.util.HashMap<String, java.util.List<String>> groups =
                new java.util.HashMap<>();

        for (String word : strs) {
            char[] letters = word.toCharArray();
            java.util.Arrays.sort(letters);
            String key = new String(letters);

            if (!groups.containsKey(key)) {
                groups.put(key, new java.util.ArrayList<>());
            }

            groups.get(key).add(word);
        }

        return new java.util.ArrayList<>(groups.values());
    }
}