package Day2;

public class Question15 {
    public static String expand(String s, int left, int right) {

        while (left >= 0 && right < s.length() &&
                s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        return s.substring(left + 1, right);
    }

    public static String longestPalindrome(String s) {
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            String s1 = expand(s, i, i);
            String s2 = expand(s, i, i + 1);

            if (s1.length() > ans.length())
                ans = s1;
            if (s2.length() > ans.length())
                ans = s2;
        }

        return ans;
    }

    public static void main(String[] args) {
        String str = "babad";

        String ans = longestPalindrome(str);
        System.out.println(ans);
    }
}
