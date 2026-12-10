//StringBuilder is a predefined java class used to create mutable strings
//unlike String,StringBuilder allows us to modify the same object without creating a new object for every modification

// public class StringBuilderr {
//     public static void main(String[] args) {
        
//         StringBuilder sb = new StringBuilder("Java");

//         sb.append(" Programming");

//         System.out.println(sb);
//     }
// }
// Important StringBuilder methods
// Method	Purpose
// append()	Adds text at the end
// insert()	Inserts text at a specific index
// delete()	Deletes characters in a range
// deleteCharAt()	Deletes one character
// replace()	Replaces a range
// reverse()	Reverses the string
// length()	Returns current length
// capacity()	Returns allocated capacity
// charAt()	Returns character at index
// setCharAt()	Changes a character

//question reverse a string
//public class Main {
//     public static void main(String[] args) {

//         String str = "Sarthak";

//         StringBuilder sb = new StringBuilder(str);

//         sb.reverse();

//         System.out.println(sb);
//     }
// }