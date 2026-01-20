package School;

public class Main {
    public static void main(String[] args) {
        Student jack = new Student("Jack", 12345);
        System.out.println(jack);
        Student matt = new Student("Matt");
        System.out.println(matt);
        Student beth = new Student("Beth");
        System.out.println(beth);
        Course c = new Course("CS", 123, 3);
        System.out.println(c);
    }
}
