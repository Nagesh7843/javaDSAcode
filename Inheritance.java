
public class Inheritance {

    public static void main(String[] args) {
        Animal lion = new Animal();
        lion.name = "sheru";
        lion.eat();
    }
}

class Animal {

    String name;

    void eat() {
        System.out.println(name);
    }
}
