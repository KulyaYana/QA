public class Product {
    private String name;
    private String productionDate;
    private String manufacturer;
    private String country;
    private double price;
    private boolean reserved;

    // Конструктор
    public Product(String name, String productionDate, String manufacturer,
                   String country, double price, boolean reserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.reserved = reserved;
    }

    // Метод вывода информации об объекте
    public void printInfo() {
        System.out.println("Товар: " + name);
        System.out.println("  Дата производства: " + productionDate);
        System.out.println("  Производитель:     " + manufacturer);
        System.out.println("  Страна:            " + country);
        System.out.println("  Цена:              " + price);
        System.out.println("  Забронирован:      " + (reserved ? "да" : "нет"));
        System.out.println("----------------------------------------");
    }

    // Точка входа и массив из 5 товаров
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.09.2024",
                "Apple Inc.", "USA", 4999, false);
        productsArray[2] = new Product("MacBook Air M3", "10.03.2024",
                "Apple Inc.", "China", 6200, true);
        productsArray[3] = new Product("PlayStation 5 Pro", "07.11.2024",
                "Sony Interactive", "Japan", 3100, false);
        productsArray[4] = new Product("Dyson V15 Detect", "20.05.2024",
                "Dyson Ltd.", "Malaysia", 2850, true);

        // Вывод информации о каждом товаре из массива
        for (Product product : productsArray) {
            product.printInfo();
        }
    }
}
