import java.util.HashMap;
import java.util.Map;

public class ProblemNo1357 {
    public static void main(String[] args) {

    }

    class Cashier {
        private int count;
        private final int n;
        private final double discount;
        private final Map<Integer,Integer> productPrice;

        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.count = 0;
            this.discount = (double) (100 - discount) / 100;
            productPrice = new HashMap<>();

            for (int i = 0; i < products.length; i++) productPrice.put(products[i], prices[i]);
        }

        public double getBill(int[] product, int[] amount) {
            count++;

            double total = 0;
            for (int i = 0; i < product.length; i++) {
                int cost = productPrice.get(product[i]);
                total += cost * amount[i];
            }

            if (count % n == 0) total = total * discount;

            return total;
        }
    }

}
