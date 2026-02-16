
public class OOPS {

    public static void main(String[] args) {
        Animal myDog = new Animal();
        Animal myCat = new Cat();
        Dog dog = new Dog();
        BankAccount accountholder = new BankAccount();

        myDog.makeSound();
        myCat.makeSound();
        dog.makeSound();
        accountholder.name = "Nagesh";
        accountholder.setpassword("Nagesh7843");
        accountholder.printpassword();

    }
}

class Animal {

    void makeSound() {
        System.out.println("Animal sounds");
    }
}

class Dog extends Animal {

    void makeSound() {
        System.out.println("Woof!");
    }
}

class Cat extends Animal {

    @Override
    void makeSound() {
        System.out.println("Cat sounds");
    }
}

class BankAccount {

    public String name;
    private String password;

    void setpassword(String pwd) {
        password = pwd;
    }

    void printpassword() {
        System.out.println(name);
        System.out.println(password);
    }

}
