package Day2;

import java.util.*;

public class Question18 {
    public static List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();

        if (p.length() > s.length()) {
            return ans;
        }

        for (int i = 0; i <= s.length() - p.length(); i++) {

            int[] freq = new int[26];

            for (int j = 0; j < p.length(); j++) {
                freq[p.charAt(j) - 'a']++;
            }

            for (int j = i; j < i + p.length(); j++) {
                freq[s.charAt(j) - 'a']--;
            }

            boolean isAnagram = true;

            for (int j = 0; j < 26; j++) {
                if (freq[j] != 0) {
                    isAnagram = false;
                    break;
                }
            }

            if (isAnagram) {
                ans.add(i);
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        String s = "cbaebabacd";
        String p = "abc";

        List<Integer> ans = findAnagrams(s, p);
        System.out.println(ans);
    }
}
