public class Main {
    public static void main(String[] args) {
        MovablePoint point = new MovablePoint(2, 3, 1, 1);
        MovableCircle circle = new MovableCircle(5, 5, 1, 1, 4);
        MovableRectangle rectangle = new MovableRectangle(
                new MovablePoint(0, 0, 2, 2),
                new MovablePoint(6, 4, 2, 2));

        point.moveRight();
        circle.moveUp();
        rectangle.moveDown();
        System.out.println("Точка: " + point);
        System.out.println("Окружность: " + circle);
        System.out.println("Прямоугольник: " + rectangle);

        String text = "Простая строка";
        ProcessStrings strings = new ProcessStrings();
        System.out.println("Длина строки: " + strings.count(text));
        System.out.println("Символы на позициях 1, 3, 5...: " + strings.oddPositions(text));
        System.out.println("Строка наоборот: " + strings.reverse(text));

        Printable[] items = {new Book("Java для начинающих"), new Magazine("Мир Java"),
                new Book("Объектное программирование")};
        System.out.println("Книги:");
        Book.printBooks(items);
        System.out.println("Журналы:");
        Magazine.printMagazines(items);

        MathCalculable math = new MathFunc();
        System.out.println("2 в степени 3: " + math.power(2, 3));
        System.out.println("Модуль числа 3 + 4i: " + math.complexModulus(3, 4));
        System.out.println("Длина окружности радиуса 2: " + 2 * math.getPi() * 2);

        Person student = new Person("Алексей");
        Product book = new Product("Учебник Java", 850.0);
        System.out.println("Имя: " + student.getName() + ", цена: " + book.getPrice());
        System.out.println("20 градусов Цельсия: " + TemperatureConverter.describeCelsius(20));

        UndoText undoText = new UndoText();
        undoText.append("Java ");
        undoText.append("проста");
        undoText.undo();
        System.out.println("После undo: " + undoText);

        ObservableText observable = new ObservableText();
        observable.addListener(value -> System.out.println("Текст изменился: " + value));
        observable.setText("Учусь программировать");

        ComputerShop shop = new ComputerShop();
        shop.add(new Computer("Lenovo", "Core i5", 16, 512));
        System.out.println("Найден компьютер: " + shop.findByBrand("Lenovo"));
    }
}

interface Movable {
    void moveUp();
    void moveDown();
    void moveLeft();
    void moveRight();
}

class MovablePoint implements Movable {
    private int x;
    private int y;
    private final int speedX;
    private final int speedY;

    MovablePoint(int x, int y, int speedX, int speedY) {
        this.x = x;
        this.y = y;
        this.speedX = speedX;
        this.speedY = speedY;
    }

    int getSpeedX() { return speedX; }
    int getSpeedY() { return speedY; }
    int getX() { return x; }
    int getY() { return y; }

    public void moveUp() { y -= speedY; }
    public void moveDown() { y += speedY; }
    public void moveLeft() { x -= speedX; }
    public void moveRight() { x += speedX; }

    public String toString() { return "(" + x + ", " + y + ")"; }
}

class MovableCircle implements Movable {
    private final MovablePoint center;
    private final int radius;

    MovableCircle(int x, int y, int speedX, int speedY, int radius) {
        center = new MovablePoint(x, y, speedX, speedY);
        this.radius = radius;
    }

    public void moveUp() { center.moveUp(); }
    public void moveDown() { center.moveDown(); }
    public void moveLeft() { center.moveLeft(); }
    public void moveRight() { center.moveRight(); }

    public String toString() { return "центр " + center + ", радиус " + radius; }
}

class MovableRectangle implements Movable {
    private final MovablePoint topLeft;
    private final MovablePoint bottomRight;

    MovableRectangle(MovablePoint topLeft, MovablePoint bottomRight) {
        this.topLeft = topLeft;
        this.bottomRight = bottomRight;
    }

    boolean speedTest() {
        return topLeft.getSpeedX() == bottomRight.getSpeedX()
                && topLeft.getSpeedY() == bottomRight.getSpeedY();
    }

    private void moveBoth(int direction) {
        if (!speedTest()) {
            throw new IllegalStateException("Скорости точек прямоугольника должны совпадать");
        }
        if (direction == 0) { topLeft.moveUp(); bottomRight.moveUp(); }
        if (direction == 1) { topLeft.moveDown(); bottomRight.moveDown(); }
        if (direction == 2) { topLeft.moveLeft(); bottomRight.moveLeft(); }
        if (direction == 3) { topLeft.moveRight(); bottomRight.moveRight(); }
    }

    public void moveUp() { moveBoth(0); }
    public void moveDown() { moveBoth(1); }
    public void moveLeft() { moveBoth(2); }
    public void moveRight() { moveBoth(3); }

    public String toString() { return "углы " + topLeft + " и " + bottomRight; }
}

interface StringWork {
    int count(String text);
    String oddPositions(String text);
    String reverse(String text);
}

class ProcessStrings implements StringWork {
    public int count(String text) { return text.length(); }

    public String oddPositions(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) result.append(text.charAt(i));
        return result.toString();
    }

    public String reverse(String text) { return new StringBuilder(text).reverse().toString(); }

}

interface Printable { void print(); }

class Book implements Printable {
    private final String name;
    Book(String name) { this.name = name; }
    public void print() { System.out.println(name); }
    static void printBooks(Printable[] items) {
        for (Printable item : items) if (item instanceof Book) item.print();
    }
}

class Magazine implements Printable {
    private final String name;
    Magazine(String name) { this.name = name; }
    public void print() { System.out.println(name); }
    static void printMagazines(Printable[] items) {
        for (Printable item : items) if (item instanceof Magazine) item.print();
    }
}

interface MathCalculable {
    double getPi();
    double power(double number, int exponent);
    double complexModulus(double real, double imaginary);
}

class MathFunc implements MathCalculable {
    public double getPi() { return Math.PI; }
    public double power(double number, int exponent) { return Math.pow(number, exponent); }
    public double complexModulus(double real, double imaginary) {
        return Math.sqrt(real * real + imaginary * imaginary);
    }
}

interface Nameable { String getName(); }

class Person implements Nameable {
    private final String name;
    Person(String name) { this.name = name; }
    public String getName() { return name; }
}

interface Priceable { double getPrice(); }

class Product implements Priceable {
    private final String name;
    private final double price;
    Product(String name, double price) { this.name = name; this.price = price; }
    public double getPrice() { return price; }
    public String toString() { return name + " — " + price + " руб."; }
}

interface Convertable { double convertCelsius(double celsius); }

class TemperatureConverter implements Convertable {
    public double convertCelsius(double celsius) { return celsius * 9 / 5 + 32; }
    static String describeCelsius(double celsius) {
        double fahrenheit = celsius * 9 / 5 + 32;
        double kelvin = celsius + 273.15;
        return fahrenheit + " °F, " + kelvin + " K";
    }
}

class UndoText {
    private final StringBuilder text = new StringBuilder();
    private final java.util.ArrayList<String> history = new java.util.ArrayList<>();
    void append(String value) { history.add(text.toString()); text.append(value); }
    void undo() {
        if (history.isEmpty()) return;
        text.setLength(0);
        text.append(history.remove(history.size() - 1));
    }
    public String toString() { return text.toString(); }
}

interface TextListener { void textChanged(String newText); }

class ObservableText {
    private String text = "";
    private final java.util.ArrayList<TextListener> listeners = new java.util.ArrayList<>();
    void addListener(TextListener listener) { listeners.add(listener); }
    void setText(String newText) {
        text = newText;
        for (TextListener listener : listeners) listener.textChanged(text);
    }
}

class Computer {
    private final String brand;
    private final String processor;
    private final int memoryGb;
    private final int diskGb;
    Computer(String brand, String processor, int memoryGb, int diskGb) {
        this.brand = brand;
        this.processor = processor;
        this.memoryGb = memoryGb;
        this.diskGb = diskGb;
    }
    String getBrand() { return brand; }
    public String toString() { return brand + ", " + processor + ", RAM " + memoryGb + " ГБ, диск " + diskGb + " ГБ"; }
}

class ComputerShop {
    private final java.util.ArrayList<Computer> computers = new java.util.ArrayList<>();
    void add(Computer computer) { computers.add(computer); }
    boolean remove(Computer computer) { return computers.remove(computer); }
    Computer findByBrand(String brand) {
        for (Computer computer : computers) if (computer.getBrand().equalsIgnoreCase(brand)) return computer;
        return null;
    }
}
