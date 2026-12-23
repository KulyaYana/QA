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
}