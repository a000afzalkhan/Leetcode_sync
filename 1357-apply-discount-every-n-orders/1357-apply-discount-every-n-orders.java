import java.util.HashMap;

class Cashier {

    private int n;
    private int discount;
    private int customerCount = 0;

    private HashMap<Integer, Integer> priceMap = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        customerCount++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {

            int price = priceMap.get(product[i]);

            total += (double) price * amount[i];
        }

        if (customerCount % n == 0) {
            total = total - (total * discount / 100.0);
        }

        return total;
    }
}