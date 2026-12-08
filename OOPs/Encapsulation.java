//Encapsulation  is an oop concept in which data and method
// that operated on the data are wraped together into a single 
// unit callled a class. It restrict the direct access to  object;s data using
// access moodifier and provides controlled access through methodds

//in simple word Encapsulation = Data Hiding + Controlled Access
// Suppose your bank account has ₹50,000.

// Can you directly open the bank's database and change your balance to ₹1,00,000?

// No.

// You can only interact with the system through permitted operations:
// - Check balance.
// - Deposit money.
// - Withdraw money.
// The internal balance is protected.

// This is the basic idea of encapsulation.

//#How to achieve Encapsulation in java
//there are 2 primary steps
//1.declare instance variable as private
//2.provide public getter and setter methods to access or modify them in controll manner


//without encapsulation
// class Student{
//     String name;
//     int age;
// }
// public class Encapsulation{
//     public static void main(String[] args) {
//         Student s=new Student();
//         s.name="sarthak";
//         s.age=-10;

//         System.out.println(s.age);
//     }
// }

//problem :Anyone with access to the public fiels can assign invalid value
//there is no validation

//WIth Encapsulation
// class Student{
//     private String name;
//     private int age;

//      public void setName(String name) {
//         this.name = name;
//     }
//     public String getName(){
//         return name;
//     }
//     //setter with validation
//     public void setAge(int age){
//         if(age>=18){
//             this.age=age;
//         }
//         else{
//             System.out.println("Invalid age");
//         }
//     }
//     public int getAge(){
//         return age;
//     }
// }
// public class Encapsulation {
//     public static void main(String[] args) {
    
//     Student s=new Student();

//     s.setName("Sathak");
//     s.setAge(21);
//     System.out.println(s.getName());
//     System.out.println(s.getAge());

//         s.setAge(-10);
//     }
    
// }
//Getter and Setter Methods
//Getter is a method used to retrieve the value of private variable
//Setter is a method used to update the value of a private varaible 

//Real life example
class Bank{
    private int balance;

    public  Bank(int balance){
        if(balance>0)
    this.balance=balance;
   }
    public int getBalance(){
        return balance;
    }

    public void deposit(int amount){
        if(amount>0){
            balance+=amount;
        }
        else{
            System.out.println("Invalid deposit");
        }
    }

    public void withdraw(int amount){
        if(amount>0 && amount<=balance){
            balance-=amount;
        }
        else{
            System.out.println("invalud withdrwal");
        }
    }
}
public class Encapsulation{
    public static void main(String[] args) {
        Bank b=new Bank(50000);
        b.deposit(10000);

        b.withdraw(5000);
        System.out.println(b.getBalance());
    }

}