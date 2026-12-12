//Genrics allows us to write classes,interfaces and methos that can wotk with different data types while maintaining
//while maintaining compile time type safety
//java is a typed langauge 

//upcasting and downcasting
//int x=5;
//long l=x; we can do it 
//but 
//long l=12453433;
//int i=l; //i cannot do it 
//int i=(int) l //casting

//upcasting
// class Animal{
//     method()
//     run()
//     eat()

// }
// class dog extends Animal{
//     bark()

// }
// can i write Animal a= new Dog(); //yes 
// i can do a.walk() a.run() a.eat() but a.bark() cannot

// specfic class -> generic class
// String s="hello";
// Object obj=s; //no casting required

// //Downcasting
// Object obj="Hello"
// String s= obj; //compilation error
// String s= (String) obj;
// //it can be dangerous some time
// Object obj=10;
// String s=(String) obj; //CLASSCAST exception

public class Demo{
    public static void main(String[] args) {
        //upcasting
        String s="Hello";
        Object obj=s;

        System.out.println(obj);

        //downcasting
        Object obj2="Sarthak";
        String s2=(String)obj2;
        System.out.println(s2);

        //it can be dangerous some time
        Object obj3=10;
        String s3=(String) obj3;
        System.out.println(s3); //.ClassCastException
    }
}

//compilation or runtime error
//int x="hello"; //compile time
// Object obj3=10;
//String s3=(String) obj3; ..runtime error
//compiation error is better than runtime because we can get it before soo priducton bug wll kles
//so code is safer better IDE support debugging


