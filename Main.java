public class Main {

    public static void main(String[] args) {

        System.out.println("=========================================");
        System.out.println("   ONLINE SHOP PRODUCT SYSTEM  (OOP)    ");
        System.out.println("=========================================\n");

        // ── Create two sample products ──────────────────────────
        Product laptop = new Product("PRD-001", "Gaming Laptop",  15_000_000, 10, "Electronics");
        Product tshirt = new Product("PRD-002", "Casual T-Shirt",      150_000,  5, "Fashion");

        // ── 1. Display product details ──────────────────────────
        System.out.println(">>> Initial Product Details\n");
        laptop.displayDetails();
        System.out.println();
        tshirt.displayDetails();

        // ── 2. Add stock ────────────────────────────────────────
        System.out.println("\n>>> Adding Stock");
        laptop.addStock(5);
        tshirt.addStock(20);

        // ── 3. Check stock availability ─────────────────────────
        System.out.println("\n>>> Checking Stock Availability");
        int wantedLaptops = 3;
        System.out.printf("  Need %d Gaming Laptop(s)? → %s%n",
                wantedLaptops,
                laptop.isStockAvailable(wantedLaptops) ? "AVAILABLE ✓" : "NOT AVAILABLE ✗");

        int wantedTshirts = 50;
        System.out.printf("  Need %d Casual T-Shirt(s)? → %s%n",
                wantedTshirts,
                tshirt.isStockAvailable(wantedTshirts) ? "AVAILABLE ✓" : "NOT AVAILABLE ✗");

        // ── 4. Apply discount ───────────────────────────────────
        System.out.println("\n>>> Applying Discounts");
        laptop.applyDiscount(10);   // 10 % off
        tshirt.applyDiscount(25);   // 25 % off

        // ── 5. Sell products ────────────────────────────────────
        System.out.println("\n>>> Selling Products");
        laptop.sellProduct(2);
        tshirt.sellProduct(3);
        tshirt.sellProduct(50);     // should fail – not enough stock

        // ── 6. Final state ──────────────────────────────────────
        System.out.println("\n>>> Final Product Details\n");
        laptop.displayDetails();
        System.out.println();
        tshirt.displayDetails();

        System.out.println("\n=========================================");
        System.out.println("           END OF DEMO                  ");
        System.out.println("=========================================");
    }
}
