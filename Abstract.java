
public class Abstract {

    public static void main(String[] args) {
        Horse h1 = new Horse();
        h1.eat();
        h1.walk();
    }
}

abstract class Animal {

    void eat() {
        System.out.println("Animal eats");
    }

    // void walk() {
    //     System.out.println("Animal walks");
    // }
    abstract void walk();
}

class Horse extends Animal {

    void walk() {
        System.out.println("Walks on four leg");
    }
}

class Chicken extends Animal {

    void walk() {
        System.out.println("chicken walk on the 2 leg");
    }
}
