class Solution {
    public String encode(java.util.List<String> strs) {
        StringBuilder encoded = new StringBuilder();

        for (String word : strs) {
            encoded.append(word.length());
            encoded.append('#');
            encoded.append(word);
        }

        return encoded.toString();
    }

    public java.util.List<String> decode(String str) {
        java.util.List<String> decoded = new java.util.ArrayList<>();
        int index = 0;

        while (index < str.length()) {
            int separator = str.indexOf('#', index);
            int length = Integer.parseInt(str.substring(index, separator));

            int start = separator + 1;
            int end = start + length;

            decoded.add(str.substring(start, end));
            index = end;
        }

        return decoded;
    }
}