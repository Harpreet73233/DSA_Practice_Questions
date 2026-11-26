package Day1;

public class Question2 {
    public static int maxProfit(int[] prices) {
        int minPrice = 999999;
        int maxProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }

    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};

        int ans = maxProfit(arr);
        System.out.println(ans);
    }
}
