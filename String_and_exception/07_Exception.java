//What is exception 
//An exception is an unwanted event that occurs during program execution and disrupt the normal flow of the program
// public class Main {
//     public static void main(String[] args) {

//         int a = 10;
//         int b = 0;

//         int result = a / b;

//         System.out.println(result);
//     }
// }

//why? becuase dividing an integer by 0 is not allowed in java
//the program terminated before reaching the print statement

//there are 2 type od exception
//1.Checked Exception are checked by the compiler at compile time
//you must either
//handle them using try-catch or
//declare them using throw
//Examples:
// - IOException
// - SQLException
// - ClassNotFoundException
// - InterruptedException

// import java.io.FileReader;
// import java.io.IOException;

// public class Main{
//     public static void main(String[] args) {
//         try{
//             FileReader fr= new FileReader("test.txt");
//         }
//         catch(IOException e){
//             System.out.println("File not found");
//         }
//     }

// }

//b.Unchechked Exceptions
//are not required to be handled or declared by the compiler
//they generally occur due to programming mistake or invalid operations
// //Examples:
// - ArithmeticException
// - NullPointerException
// - ArrayIndexOutOfBoundsException
// - NumberFormatException
// - ClassCastException

// public class Main {
//     public static void main(String[] args) {

//         int[] arr = {10, 20, 30};

//         System.out.println(arr[5]);
//     }
// }

// 4. Exception vs Error
// Exception	Error
// Often recoverable	Usually serious
// Can often be handled	Generally not meant to be handled
// Example: IOException	Example: OutOfMemoryError
// Application-level problems	JVM/system-level problems

// Real-world example
// Imagine you're developing a banking application.

// A user tries to withdraw ₹10,000 when the account balance is ₹5,000.

// You can create a custom exception such as:

// InsufficientBalanceException

// This allows you to handle the business rule properly instead of allowing unexpected behavior.

// We'll implement custom exceptions later.