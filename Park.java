public class Park {
    private String parkName;

    // Конструктор внешнего класса
    public Park(String parkName) {
        this.parkName = parkName;
    }

    // Внутренний класс для хранения информации об аттракционах
    public class Attraction {
        private String name;
        private String workingHours;
        private double price;

        public Attraction(String name, String workingHours, double price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        // Метод вывода информации об аттракционе
        public void printInfo() {
            System.out.println("Парк: " + parkName);
            System.out.println("  Аттракцион:   " + name);
            System.out.println("  Время работы: " + workingHours);
            System.out.println("  Стоимость:    " + price + " руб.");
            System.out.println("----------------------------------------");
        }
    }

    // Проверка работы программы
    public static void main(String[] args) {
        Park park = new Park("Городской парк");

        // Объекты внутреннего класса создаются через объект внешнего класса (park.new)
        Park.Attraction ferrisWheel = park.new Attraction("Колесо обозрения", "10:00 - 22:00", 500.0);
        Park.Attraction rollerCoaster = park.new Attraction("Американские горки", "11:00 - 21:00", 750.0);
        Park.Attraction carousel = park.new Attraction("Детская карусель", "09:00 - 20:00", 300.0);

        ferrisWheel.printInfo();
        rollerCoaster.printInfo();
        carousel.printInfo();
    }
}