//this keyword  is a refrence variable that refers to the current
//object of a class.It uis used to access the current object's instace
//variable,methods and constructor


//this mean the current object
class Student {

    String name;
    int age;

    Student(String name, int age) {

        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println(name);
        System.out.println(age);
    }
}

public class this_keyword {

    public static void main(String[] args) {

        Student s1 = new Student("Sarthak", 21);

        s1.display();
    }
}

