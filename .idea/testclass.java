
public class testclass {

    public static void main(String[] args) {
        Animal lion = new Animal();
        lion.marks = 10;
        lion.name = "sheru";
        lion.print();
    }
}

class Animal {

    int marks;
    String name;

    void print() {
        System.err.println(name);
        System.err.println(marks);

    }

}
