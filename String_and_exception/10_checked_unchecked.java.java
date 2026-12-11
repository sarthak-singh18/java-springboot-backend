// 1. What are Checked Exceptions?
// Checked exceptions are exceptions that the Java compiler checks at compile time.

// If a method can throw a checked exception, you must either:
// 1. Handle it using try-catch.
// 2. Declare it using throws.
// Example
// import java.io.*;

// public class Main {

//     public static void main(String[] args) {

//         try {
//             FileReader file = new FileReader("data.txt");
//             System.out.println("File opened");
//             file.close();
//         }
//         catch (IOException e) {
//             System.out.println("File not found");
//         }
//     }
// }


// If you remove the try-catch and don't declare the exception, Java gives a compilation error.

// Common checked exceptions:
// Exception	Reason
// IOException	Input/output failure
// SQLException	Database access failure
// ClassNotFoundException	Class cannot be found
// InterruptedException	Thread interrupted
// FileNotFoundException	File does not exist

// 2. What are Unchecked Exceptions?
// Unchecked exceptions are exceptions that the compiler does not require you to catch or declare.

// They generally extend RuntimeException.

// Example:
// public class Main {

//     public static void main(String[] args) {

//         int a = 10;
//         int b = 0;

//         int result = a / b;

//         System.out.println(result);
//     }
// }


// Output:
// Exception in thread "main"
// java.lang.ArithmeticException: / by zero


// The code compiles successfully but fails during execution.

// Common unchecked exceptions:
// Exception	Reason
// ArithmeticException	Invalid arithmetic operation
// NullPointerException	Accessing a member through null
// ArrayIndexOutOfBoundsException	Invalid array index
// NumberFormatException	Invalid string-to-number conversion
// ClassCastException	Invalid type casting
// IllegalArgumentException	Invalid method argument

// 3. Internal hierarchy
// Understand this hierarchy:
// Throwable


// Error


// Serious JVM problems
// OutOfMemoryErrorStackOverflowError

// Exception


// Two categories
// Checked exceptionsRuntimeException (unchecked)



// Remember:
// - Exception → checked exceptions are generally here.
// - RuntimeException → unchecked exceptions.
// - Error → serious JVM/system-level problems.
// 4. Checked vs Unchecked: Complete comparison
// Feature	Checked	Unchecked
// Compiler checks	Yes	No
// Handling mandatory	Yes, catch or declare	No
// Occurrence	Often external conditions	Often programming mistakes
// Parent category	Exception	RuntimeException
// Example	IOException	NullPointerException

// 5. Real-world example
// Imagine you're developing a Java backend application.

// You have two situations:

// Situation A: Database connection

// Your application cannot connect to the database.

// This may result in SQLException, a checked exception.

// Situation B: Invalid user input

// Your application receives an invalid age or amount.

// You might throw IllegalArgumentException, an unchecked exception.

// Example:
// public class Main {

//     static void validateAge(int age) {

//         if (age < 18) {
//             throw new IllegalArgumentException(
//                 "Age must be 18 or above"
//             );
//         }

//         System.out.println("Valid age");
//     }

//     public static void main(String[] args) {

//         validateAge(16);
//     }
// }


// Output:
// Exception in thread "main"
// java.lang.IllegalArgumentException:
// Age must be 18 or above


// Notice that no throws declaration is required.

// 6. Interview questions
// Q1. Does a checked exception always occur at compile time?

// No. The compiler checks whether the exception is handled or declared. The actual exception usually occurs during program execution.

// Q2. Is NullPointerException checked or unchecked?

// Unchecked.

// Q3. Is FileNotFoundException checked or unchecked?

// Checked. It extends IOException.

// Q4. Can we handle unchecked exceptions using try-catch?

// Yes. Both checked and unchecked exceptions can be handled using try-catch.

// Q5. Why does Java have checked exceptions?

// They force developers to account for certain exceptional conditions that may arise during operations such as file handling and database access.