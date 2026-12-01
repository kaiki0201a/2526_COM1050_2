import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Cashier {
    int n;
    int discount;
    int[] products;
    int[] prices;
    int cur = 1;

    Map<Integer, Integer> map = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;

        for (int i = 0; i < products.length; i++){
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        int res = 0;
        for (int i = 0; i < product.length; i++){
            res += map.get(product[i]) * amount[i];
        }

        cur++;
        return ((cur-1) % n == 0) ?(double) res * (100 - discount)/100 : res;
    }
}
