//brute force

public class StockProfit {
    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 8, 3, 9};
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int profit = arr[j] - arr[i];
                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = arr[i];
                    sellPrice = arr[j];
                }
            }
        }
        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}