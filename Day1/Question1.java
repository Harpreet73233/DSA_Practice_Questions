package Day1;

public class Question1 {
    public static int[] twoSum(int[] nums, int target) {
        int[] ans = new int[2];

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                int sum = nums[i] + nums[j];

                if (sum == target) {
                    ans[0] = i;
                    ans[1] = j;
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        int[] arr = { 2, 7, 11, 15 };
        int target = 9;

        int[] ans = new int[2];
        ans = twoSum(arr, target);

        for(int i : ans){
            System.out.print(i + " ");
        }
    }
}
