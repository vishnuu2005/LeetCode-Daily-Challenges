import java.util.HashSet;

class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> seen = new HashSet<>();
        HashSet<String> repeated = new HashSet<>();
        for (String word : arr) {
            if (!seen.add(word)) {
                repeated.add(word);
            }
        }
        for (String word : arr) {
            if (!repeated.contains(word)) {
                k--;
                if (k == 0) {
                    return word;
                }
            }
        }
        return "";
    }
}