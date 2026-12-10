//What is polymorphism
//is an oops concept in which a single entity can take multiple form
//poly = many  morph= many
//in simple word the same method call can behave differently depending on the actual object
// Real-world example
// Consider a parent class Animal.

// Different animals make different sounds:
// - Dog → Barks
// - Cat → Meows
// - Cow → Moos
// The method sound() behaves differently for different objects.
class Animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}
class Dog extends Animal{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("cat mewos");
    }
}
public class Polymorphism {
    public static void main(String[] args) {
        Animal a;
        a=new Dog();
        a.sound();

        a=new Cat();
        a.sound();
    }
    
}

// Understand these two lines carefully:
// Animal a;

// a = new Dog();


// - Animal is the reference type.
// - Dog is the actual object type.
// - A parent reference can point to a child object.
// This is called upcasting.

//Upcasting is the process of converting a child class refrence into a parent class refrence
