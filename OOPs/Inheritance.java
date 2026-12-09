//Inheritance is a oops mechanism in which one class acquire the accesible properties and
//behaviour of another class.It allows code reusabiltiy,method overriding and estavlishes 
//IS-A relationship between classes

//parent class:- class whose members are inherited
//child class:- class that extends another class
//extends keyword used for class inheritance e.g

// class Animal {
// }

// class Dog extends Animal {
// }

// class Animal {

//     String name = "Animal";

//     void eat() {
//         System.out.println("Animal is eating");
//     }
// }

// class Dog extends Animal {

//     void bark() {
//         System.out.println("Dog is barking");
//     }
// }

// public class Inheritance {

//     public static void main(String[] args) {

//         Dog d = new Dog();

//         System.out.println(d.name);

//         d.eat();

//         d.bark();
//     }
// }

//Type of Inheritance in Java
//there are mainly 5 type
//1.Single Inheritance
//2.Multilevel Inheritance
//3/Heirachial Inheritance
//4.Multiple Inheritance
//5.Hybrid Inheritance

//1.Single inheritance -> one parent one child
// class Animal{
//     void eat(){
//         System.out.println("Eating");
//     }
// }

// class Dog extends Animal{
//     void bark(){
//         System.out.println("barking");
//     }
// }

// public class Inheritance {
//     public static void main(String[] args) {
//         Dog d=new Dog();
//         d.eat();
//         d.bark();
//     }
// }

//2.Multilevel Inheritance
//when a class inherits from another derived class,forming a 
//chain of inheritance,it is called multilevel ineritance.

// class Animal {

//     void eat() {
//         System.out.println("Eating");
//     }
// }

// class Dog extends Animal {

//     void bark() {
//         System.out.println("Barking");
//     }
// }

// class Puppy extends Dog {

//     void weep() {
//         System.out.println("Weeping");
//     }
// }

// public class Inheritance{

//     public static void main(String[] args) {

//         Puppy p = new Puppy();

//         p.eat();
//         p.bark();
//         p.weep();
//     }
// }

//3.Hierarchical Inheritance
//when multiple child classes inherit from the same parent class

// class Vehicle {

//     void start() {
//         System.out.println("Vehicle starts");
//     }
// }

// class Car extends Vehicle {

//     void drive() {
//         System.out.println("Car is driving");
//     }
// }

// class Bike extends Vehicle {

//     void ride() {
//         System.out.println("Bike is riding");
//     }
// }

// public class Inheritance{

//     public static void main(String[] args) {

//         Car c = new Car();
//         Bike b = new Bike();

//         c.start();
//         c.drive();

//         b.start();
//         b.ride();
//     }
// }

//4.Multiple Inheritance
//when one child class inherit from more than one parent class

//Important:Java does not support multiple inheritance through classes
// class A {
//     void show() {
//         System.out.println("A");
//     }
// }

// class B {
//     void show() {
//         System.out.println("B");
//     }
// }

// // Compilation error
// class C extends A, B {
// }

//why doesn't java support it?
//Becuase of the diamond problem
//suppose both parent classes have method name show()
//if the child inherit both method which one should it's execute?
//A's show() or B's show()
//that's create ambiguity. java avoids this issue by not allowing a class to extend multiple class
//however java supports implemmeting multipel interfaces

//5.Hybrid Inheritance
//it is a combination of two or more types of inheritance
//java doesn't support inheritance through multiple class iherianve but using interfaces it can 

//Inheritance and Constructor
//Constructors are not inherited,but a child constructor invokes a parent constructor
// class Parent{
//     Parent(){
//         System.out.println("Parent Constructor");
//     }
// }
// class Child extends Parent{
//     Child(){
//         System.out.println("Child Constructor");
//     }
// }
// public class Inheritance {

//     public static void main(String[] args) {
//         Child c=new Child();
//     }
// }

//why does the parent constructor execute first?
//because the child object must first initialse it parent-class portion before its own constructor complt
//by default java insert an implicit super() call as the first constructor statement when no explicit cnstrucotr invocation is writeen



//Method overriding in inheritance
//method overriding occurs when child class provide its own implementation of an inherited instance
//method using the same method signature
// class Animal{
//     void sound(){
//         System.out.println("Animal make sound");
//     }
// }

// class Dog extends Animal{
//     @Override 
//     void sound(){
//         System.out.println("Dog barks");
//     }
// }
// public class Inheritance{
//     public static void main(String[] args) {
//         Dog d=new Dog();
//         d.sound();
//     }
// }