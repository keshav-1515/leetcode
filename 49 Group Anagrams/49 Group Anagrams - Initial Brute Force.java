import java.util.*;

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<String> words = new ArrayList<>(Arrays.asList(strs));
        List<List<String>> result = new ArrayList<>();

        while (words.size() > 0) {

            String first = words.get(0);
            int[] freq1 = frequency(first);

            List<String> group = new ArrayList<>();
            group.add(first);

            int i = 1;

            while (i < words.size()) {

                String current = words.get(i);
                int[] freq2 = frequency(current);

                if (Arrays.equals(freq1, freq2)) {
                    group.add(current);
                    words.remove(i);
                } else {
                    i++;
                }
            }

            words.remove(0);
            result.add(group);
        }

        return result;
    }

    public int[] frequency(String word) {

        int[] freq = new int[26];

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            freq[ch - 'a']++;
        }

        return freq;
    }
}
