//Optimized

public class StockProfitOP {
    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 8, 3, 9};

        int minPrice = arr[0];
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;

        for (int i = 1; i < arr.length; i++) {
            int profit = arr[i] - minPrice;

            if (profit > maxProfit) {
                maxProfit = profit;
                buyPrice = minPrice;
                sellPrice = arr[i];
            }

            if (arr[i] < minPrice) {
                minPrice = arr[i];
            }
        }

        System.out.println("Maximum Profit: " + maxProfit);
        System.out.println("Buy Price: " + buyPrice);
        System.out.println("Sell Price: " + sellPrice);
    }
}