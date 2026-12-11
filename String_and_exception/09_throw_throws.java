//What is throw 
//the throw keyword is used to explicity throw an exception from a method or block of code
//in simple word when u want to generate an exception ourself based on a condition you use throw


//public class Main {
//     public static void main(String[] args) {

//         int age = 16;

//         if (age < 18) {
//             throw new ArithmeticException("Not eligible to vote");
//         }

//         System.out.println("Eligible to vote");
//     }
// }

//o/p Exception in thread "main" java.lang.ArithmeticException:
// Not eligible to vote

//2.Handling a thrownn exception
//public class Main {
//     public static void main(String[] args) {

//         try {
//             int age = 16;

//             if (age < 18) {
//                 throw new ArithmeticException("Underage");
//             }

//             System.out.println("Eligible");

//         }
//         catch (ArithmeticException e) {
//             System.out.println(e.getMessage());
//         }

//         System.out.println("Program completed");
//     }
// }


//what is throws
//the throws keyword is used in a method declration to indicate that the method may pass certain exceptions to its caller
// i am not handling this exception here the caller must handle it or declare it further
//using throws
// import java.io.*;

// public class Main {

//     static void readFile() throws IOException {

//         FileReader fr = new FileReader("data.txt");

//         fr.close();
//     }

//     public static void main(String[] args) {

//         try {
//             readFile();
//         }
//         catch (IOException e) {
//             System.out.println("File error occurred");
//         }
//     }
// }