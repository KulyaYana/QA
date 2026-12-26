public class Lesson_3 {
    public static void Lesson_3(String[] args) {
        // Создание животных
        Dog bobik = new Dog("Бобик");
        Dog sharik = new Dog("Шарик");
        Cat murzik = new Cat("Мурзик");
        Cat barsik = new Cat("Барсик");
        Cat vaska = new Cat("Васька");

        // Демонстрация бега и плавания
        bobik.run(150);
        bobik.run(600);
        bobik.swim(5);
        bobik.swim(15);

        murzik.run(100);
        murzik.run(250);
        murzik.swim(5);

        // Подсчет созданных животных
        System.out.println("\nВсего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        // Массив котов и миска с едой
        Cat[] cats = { murzik, barsik, vaska };
        Bowl bowl = new Bowl(20);

        System.out.println("\n--- Кормление котов ---");
        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }

        // Информация о сытости котов
        System.out.println("\n--- Сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.name + " сыт: " + cat.isSatiety());
        }
        System.out.println("Остаток еды в миске: " + bowl.getFood());

        // Добавление еды в миску и повторное кормление
        System.out.println("\n--- Добавляем еду и кормим снова ---");
        bowl.addFood(15);
        for (Cat cat : cats) {
            if (!cat.isSatiety()) {
                cat.eat(bowl, 10);
            }
        }

        System.out.println("\n--- Итоговая сытость котов ---");
        for (Cat cat : cats) {
            System.out.println(cat.name + " сыт: " + cat.isSatiety());
        }
        System.out.println("Остаток еды в миске: " + bowl.getFood());
    }
}

// ==================== Animal ====================
abstract class Animal {
    protected String name;
    protected int runLimit;
    protected int swimLimit;
    protected static int animalCount = 0;

    public Animal(String name, int runLimit, int swimLimit) {
        this.name = name;
        this.runLimit = runLimit;
        this.swimLimit = swimLimit;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= runLimit) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (максимум " + runLimit + " м.)");
        }
    }

    public void swim(int distance) {
        if (swimLimit == 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= swimLimit) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance
                    + " м. (максимум " + swimLimit + " м.)");
        }
    }

    public static int getAnimalCount() {
        return animalCount;
    }
}

// ==================== Dog ====================
class Dog extends Animal {
    private static int dogCount = 0;

    public Dog(String name) {
        super(name, 500, 10);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }
}

// ==================== Cat ====================
class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety;

    public Cat(String name) {
        super(name, 200, 0);
        this.satiety = false;
        catCount++;
    }

    public static int getCatCount() {
        return catCount;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.getFood() >= amount) {
            bowl.decreaseFood(amount);
            satiety = true;
            System.out.println(name + " покушал " + amount
                    + " ед. из миски. Сытость: true");
        } else {
            System.out.println(name + " не смог покушать: в миске недостаточно еды (нужно "
                    + amount + ", есть " + bowl.getFood() + "). Сытость: " + satiety);
        }
    }
}

// ==================== Bowl ====================
class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    public int getFood() {
        return food;
    }

    public void decreaseFood(int amount) {
        if (food >= amount) {
            food -= amount;
        }
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("В миску добавлено " + amount
                    + " ед. Теперь в миске: " + food);
        }
    }
}
