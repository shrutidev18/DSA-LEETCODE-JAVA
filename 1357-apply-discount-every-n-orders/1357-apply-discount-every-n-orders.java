class Cashier {
    private int customerCount;
    private int n;
    private int discount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.customerCount = 0;
        this.n = n;
        this.discount = discount;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            this.priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double subtotal = 0.0;

        for (int i = 0; i < product.length; i++) {
            subtotal += priceMap.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            return subtotal - (subtotal * discount) / 100.0;
        }

        return subtotal;
    }
}


/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */