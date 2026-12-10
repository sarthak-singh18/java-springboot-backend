//What is String 
//A string is a sequence of characters used to store text
//in java string is a predefined class available in the java.lang package
package String_and_exception;

// public class StringDemo{
//     public static void main(String[] args) {
//         String name = "Sarthak";
//         System.out.println(name);
//     }
    
// }

//two way to create string
//method 1 using string literal
// String s1="Java";
// String s2="java";
//Both variable refer to the same String object in the String pool

//MEthod 2 using new Keword
// String s1=new String("Java");
// String s2=new String("Java");

//here two separte string object are created in heap memory

//Important string methods
//length() returns string length
//charAt(i) returns character at index
//substring() extract part of string
//toUpperCase convert to uppercase
//toLowerCase convert to lowercase
//equals() comapared content
//equalsIgnoreCase() compares ignoring case
//contains() check whether text exists
//indexof() returns first matching index
//replace() replaces characters/text
//trim() remove leading//trailing spaces
//isEmpty() check whether the lenght is zero

public class StringDemo{
    public static void main(String[] args) {

        String name = "Sarthak Singh";

        System.out.println(name.length());
        System.out.println(name.charAt(0));
        System.out.println(name.toUpperCase());
        System.out.println(name.substring(0, 7));
        System.out.println(name.contains("Singh"));
    }
}

//important interview concept 
//unlinke c++ java string is an object
//String name="Sarthak";
//here String is a class //name is the refernce varaible //Sarthak is string object

//String is a non primitive refrence type becuase it is a predifined java class
//string is immutable once created it its contents cannot be changed
//strings literals are stored in string pool while objects created using new String() are allocated separlty on the heap
