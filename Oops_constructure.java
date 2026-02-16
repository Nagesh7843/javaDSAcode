
public class Oops_constructure {

    public static void main(String args[]) {
        Student s1 = new Student();
        Student s2 = new Student("Name");
        Student s3 = new Student(12);
        Student s4 = new Student("Nagesh", 12);
        // s1.setname("Nagesh");
        // System.out.println(s1.getname());
        // s1.setrollno(21);
        // System.out.println(s1.getrollno());
    }
}

class Student {

    private String name;
    private int rolllno;

    Student() {
        System.out.println("this is constructure call....");
    }

    Student(String name) {
        this.name = name;
    }

    Student(int rolllno) {
        this.rolllno = rolllno;
    }

    Student(String name, int rolllno) {
        this.name = name;
        this.rolllno = rolllno;
    }

    // void setname(String name) {
    //     this.name = name;
    // }
    // void setrollno(int rollno) {
    //     this.rolllno = rollno;
    // }
    // String getname() {
    //     return this.name;
    // }
    // int getrollno() {
    //     return this.rolllno;
    // }
}
