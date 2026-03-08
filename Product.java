public class Product {

    // ─── Fields ───────────────────────────────────────────────
    private String productId;
    private String productName;
    private double price;
    private int    stock;
    private String category;

    // ─── Constructor ──────────────────────────────────────────
    public Product(String productId, String productName, double price,
                   int stock, String category) {
        this.productId   = productId;
        this.productName = productName;
        this.price       = price;
        this.stock       = stock;
        this.category    = category;
    }

    // ─── Getters ──────────────────────────────────────────────
    public String getProductId()   { return productId; }
    public String getProductName() { return productName; }
    public double getPrice()       { return price; }
    public int    getStock()       { return stock; }
    public String getCategory()    { return category; }

    // ─── 1. Add Stock ─────────────────────────────────────────
    /**
     * Adds the given quantity to the current stock.
     *
     * @param quantity amount to add (must be > 0)
     */
    public void addStock(int quantity) {
        if (quantity <= 0) {
            System.out.println("[ERROR] Quantity to add must be greater than 0.");
            return;
        }
        stock += quantity;
        System.out.printf("[STOCK]  Added %d unit(s) to '%s'. New stock: %d%n",
                quantity, productName, stock);
    }

    // ─── 2. Sell Product ──────────────────────────────────────
    /**
     * Reduces stock by the given quantity (simulates a sale).
     *
     * @param quantity number of units to sell
     */
    public void sellProduct(int quantity) {
        if (quantity <= 0) {
            System.out.println("[ERROR] Quantity to sell must be greater than 0.");
            return;
        }
        if (!isStockAvailable(quantity)) {
            System.out.printf("[ERROR] Cannot sell %d unit(s) of '%s'. Only %d in stock.%n",
                    quantity, productName, stock);
            return;
        }
        stock -= quantity;
        double total = price * quantity;
        System.out.printf("[SOLD]   %d unit(s) of '%s' sold. Total: Rp %.2f | Remaining stock: %d%n",
                quantity, productName, total, stock);
    }

    // ─── 3. Display Product Details ───────────────────────────
    /**
     * Prints a formatted summary of the product.
     */
    public void displayDetails() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║         PRODUCT DETAILS              ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf( "║  ID       : %-24s║%n", productId);
        System.out.printf( "║  Name     : %-24s║%n", productName);
        System.out.printf( "║  Price    : Rp %-21.2f║%n", price);
        System.out.printf( "║  Stock    : %-24d║%n", stock);
        System.out.printf( "║  Category : %-24s║%n", category);
        System.out.println("╚══════════════════════════════════════╝");
    }

    // ─── 4. Apply Discount ────────────────────────────────────
    /**
     * Applies a percentage discount to the product price.
     *
     * @param discountPercent discount in percent (e.g., 10 for 10 %)
     */
    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0 || discountPercent >= 100) {
            System.out.println("[ERROR] Discount must be between 0 and 100 percent.");
            return;
        }
        double discountAmount = price * (discountPercent / 100);
        double newPrice       = price - discountAmount;
        System.out.printf("[DISC]   %.1f%% discount applied to '%s'. Rp %.2f → Rp %.2f%n",
                discountPercent, productName, price, newPrice);
        price = newPrice;
    }

    // ─── 5. Check Stock Availability ─────────────────────────
    /**
     * Returns true if enough stock is available for the requested quantity.
     *
     * @param quantity desired quantity
     * @return true if stock >= quantity
     */
    public boolean isStockAvailable(int quantity) {
        return stock >= quantity;
    }

    /**
     * Convenience overload – checks whether any stock is available at all.
     */
    public boolean isStockAvailable() {
        return stock > 0;
    }
}
