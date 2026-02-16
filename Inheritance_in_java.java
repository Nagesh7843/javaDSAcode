
public class Inheritance_in_java {

    public static void main(String[] args) {
        Animal lion = new Animal();
        lion.name = "Sheru";
        lion.category = "carnivorous";
        lion.subcategory = "male";
        Herbivorous cow = new Herbivorous();
        cow.name = "shubhra";
        cow.category = "jarshi";
        cow.subcategory = "female";
        Carnivorous tiger = new Carnivorous();
        tiger.eat = "meat";
        tiger.name = "mangru";
        tiger.category = "carnivorous";
        tiger.subcategory = "male";
        lion.get();
        cow.get();
        tiger.get();
    }
}

class Animal {

    String name;
    String category;
    String subcategory;

    void get() {
        System.out.println(name);
        System.out.println(category);
        System.out.println(subcategory);
    }
}

class Herbivorous extends Animal {

    String eat;

    void eats() {
        System.out.println(name);
        System.out.println(category);
        System.out.println(subcategory);
        System.out.println("Cow eats grass..:");
    }
}

class Carnivorous extends Animal {

    String eat;

    void eat() {
        System.out.println(name);
        System.out.println(category);
        System.out.println(subcategory);
        System.out.println("Lion eats meat..:");
    }
}
