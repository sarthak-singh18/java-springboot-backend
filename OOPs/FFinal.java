//the final keyword in java is used to restrict modification
//the final keyword in java is a non-acces modifier used to restrict
//variable,methods and classes from being modified, overridden or inherited

//There are three main use of java
//1.Final variable
//2.final method
//3.final class

//Final variable 
//A variable is declared with the final keyword cannot be reassigned after initialization
//eg
// class Main{
//     public static void main(String[] args) {
//         final int age=21;
//         System.out.println(age);

//         //age=22; //Compilation error
//     }
// }

//Final method
//A method declared with final cannot be overriden by a child class


// class Animal {

//     final void sound() {
//         System.out.println("Animal makes sound");
//     }
// }

// class Dog extends Animal {

//     // Cannot override sound()
//     /*
//     void sound() {
//         System.out.println("Dog barks");
//     }
//     */
// }

// public class FFinal {
//     public static void main(String[] args) {

//         Dog d = new Dog();

//         d.sound();
//     }
// }

//important:Interview point: A final method can be inherited and called, but cannot be overridden.''

//3.Final class
//a final classs is a class that cannot be inherited by another class
// final class Animal {

//     void sound() {
//         System.out.println("Animal makes sound");
//     }
// }

// // Compilation error
// /*
// class Dog extends Animal {

// }
// */

//public class FFinal {
//     public static void main(String[] args) {

//         Animal a = new Animal();

//         a.sound();
//     }
// }