public class Lesson_3 {
    public static void Lesson_3(String[] args) {
        Shape circle = new Circle(5.0, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4.0, 6.0, "Синий", "Белый");
        Shape triangle = new Triangle(3.0, 4.0, 5.0, "Зелёный", "Серый");

        Shape[] shapes = { circle, rectangle, triangle };

        for (Shape shape : shapes) {
            shape.printInfo();
        }
    }
}

interface Shape {
    String getName();
    String getFillColor();
    String getBorderColor();
    double getPerimeter();
    double getArea();

    default boolean isValid() {
        return getPerimeter() > 0 && getArea() > 0;
    }

    default void printInfo() {
        System.out.println(getName()
                + " | P=" + String.format("%.2f", getPerimeter())
                + " | S=" + String.format("%.2f", getArea())
                + " | фон=" + getFillColor()
                + " | граница=" + getBorderColor());
    }
}

class Circle implements Shape {
    private final double radius;
    private final String fillColor;
    private final String borderColor;

    public Circle(double radius, String fillColor, String borderColor) {
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override public String getName()        { return "Круг"; }
    @Override public String getFillColor()   { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private final double width;
    private final double height;
    private final String fillColor;
    private final String borderColor;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override public String getName()        { return "Прямоугольник"; }
    @Override public String getFillColor()   { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public double getArea() {
        return width * height;
    }
}

class Triangle implements Shape {
    private final double a, b, c;
    private final String fillColor;
    private final String borderColor;

    public Triangle(double a, double b, double c, String fillColor, String borderColor) {
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Треугольник с такими сторонами не существует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override public String getName()        { return "Треугольник"; }
    @Override public String getFillColor()   { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override
    public double getPerimeter() {
        return a + b + c;
    }

    @Override
    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
