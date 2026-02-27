public class Person {
    private String name;
    private int age;
    private String city;

    public Person(String name, int age, String city) {
        this.name = name;
        this.age = age;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void greet() {
        System.out.println("Hello " + name);
    }
}

public class Basic { // Class name starts with an uppercase letter
    public static void main(String[] args) {
        int number = 10;
        double price = 19.99;
        Person p = new Person("Vardhan", 20, "Visakhapatnam");
        p.greet();
    }
}
