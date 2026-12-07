class ProductFilter {

    void filterProducts(String category) {
        System.out.println("Searching by category: " + category);
    }

    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching by price range: $"
                + minPrice + " - $" + maxPrice);
    }

    void filterProducts(String brand, int choice) {
        System.out.println("Searching by brand: " + brand);
    }

    void filterProducts(String category, double minPrice,
                        double maxPrice) {
        System.out.println("Category: " + category);
        System.out.println("Price: $" + minPrice + " - $" + maxPrice);
    }

    void filterProducts(String category, double minPrice,
                        double maxPrice, String brand) {
        System.out.println("Category: " + category);
        System.out.println("Price: $" + minPrice + " - $" + maxPrice);
        System.out.println("Brand: " + brand);
    }

    public static void main(String[] args) {

        ProductFilter obj = new ProductFilter();

        obj.filterProducts("Electronics");

        obj.filterProducts(100, 500);

        obj.filterProducts("Apple", 1);

        obj.filterProducts("Electronics", 100, 500);

        obj.filterProducts("Electronics", 100, 500, "Apple");
    }
}