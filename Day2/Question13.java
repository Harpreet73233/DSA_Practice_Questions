package Day2;

import java.util.*;

public class Question13 {
    public static int lengthOfLongestSubstring(String s) {
        int maxlen = 0;

        for(int i = 0; i < s.length(); i++){
            HashSet<Character> set = new HashSet<>();

            for(int j = i; j < s.length(); j++){
                if(set.contains(s.charAt(j))){
                    break;
                }
                set.add(s.charAt(j));
            }
            maxlen = Math.max(maxlen, set.size());
        }
        return maxlen;
    }

    public static void main(String[] args) {
        String s = "abcabcbb";

        int ans = lengthOfLongestSubstring(s);
        System.out.println(ans);
    }
}
