//try-catch-finall in java
//why do we need exception handling?
// public class Main{
//     public static void main(String[] args) {
//         int a=10;
//         int b=0;
//         int result=a/b;
//         System.out.println(result);
//         System.out.println("programm is completed");
//     }
// }

//o/p Exception in thread "main" java.lang.ArithmeticException: / by zero
//the last statement never executes becuase the exception interrupts normal execution
//soln use try-catch

//what is try-catch
//try{
//Risky code
//}
// catch(ExceptionType e){
//     //exception handling
// }
// public class Main{
//     public static void main(String[] args) {
//         try{
//         int a=10;
//         int b=0;
//         int result=a/b;
//         System.out.println(result);
//         }
//         catch(ArithmeticException e){
//             System.out.println("cannot divide by 0");
//         }
//         System.out.println("program complted");
//     }
// }

//the exception is handled so executuon continues after the catch block


// //Multiple catch block
// public class Main {
//     public static void main(String[] args) {

//         try {
//             int[] arr = {10, 20, 30};

//             System.out.println(arr[5]);

//             int result = 10 / 0;
//         }
//         catch (ArithmeticException e) {
//             System.out.println("Arithmetic error");
//         }
//         catch (ArrayIndexOutOfBoundsException e) {
//             System.out.println("Invalid array index");
//         }
//     }
// }
//o/p Invalid array index
//Why didn't ArithmeticException occur?

// Because arr[5] throws an exception first. The remaining statements in the try block are skipped.
// Important: Catch blocks must be ordered from more specific exceptions to more general exceptions.