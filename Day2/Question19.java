package Day2;

public class Question19 {
    public static  int characterReplacement(String s, int k) {
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            int[] freq = new int[26];
            int maxFreq = 0;

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                freq[ch - 'A']++;

                maxFreq = Math.max(maxFreq, freq[ch - 'A']);

                int windowLength = j - i + 1;

                int replacements = windowLength - maxFreq;

                if (replacements <= k) {
                    maxLength = Math.max(maxLength, windowLength);
                } else {
                    break;
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String s = "ABAB";
        int k = 2;
        int ans = characterReplacement(s, k);

        System.out.println(ans);
    }
}
