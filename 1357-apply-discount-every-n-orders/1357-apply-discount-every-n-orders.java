class Cashier {
    private int customerCount;
    private int n;
    private int discountPercentage;
    private Map<Integer, Integer> productPriceMap = new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discountPercentage = discount;
      
        for (int i = 0; i < products.length; i++) {
            productPriceMap.put(products[i], prices[i]);
        }
    }
    public double getBill(int[] product, int[] amount) {
        customerCount++;
        int applicableDiscount = (customerCount % n == 0) ? discountPercentage : 0;
      
        double totalBill = 0.0;
        for (int i = 0; i < product.length; i++) {
            int productId = product[i];
            int quantity = amount[i];
            int subtotal = productPriceMap.get(productId) * quantity;
            totalBill += subtotal - (applicableDiscount * subtotal) / 100.0;
        }
        return totalBill;
    }
}