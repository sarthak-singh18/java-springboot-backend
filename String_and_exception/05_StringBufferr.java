//String Buffer is a predefined java class used to create multiple strings
//like StringBuilder it allows you to modify the existing object withot creating a new string object for every modification
// The main difference is:
// - StringBuffer is synchronized (thread-safe for its synchronized methods).
// - StringBuilder is not synchronized.
// public class StringBufferr{
//     public static void main(String[] args) {
//         StringBuffer sb=new StringBuffer("Sarthak");
//         sb.append(" Singh");
//         System.out.println(sb);
//     }
// }
//the original stringBuffer is modified
//Important StringBuffer methods
// StringBuffer provides many of the same methods as StringBuilder.
// Method	Purpose
// append()	Adds text at the end
// insert()	Inserts text at an index
// delete()	Deletes characters
// replace()	Replaces characters
// reverse()	Reverses the string
// capacity()	Returns current capacity
// length()	Returns current length
// charAt()	Returns a character
// setCharAt()	Changes a character

//public class Main {
    // public static void main(String[] args) {

    //     StringBuffer sb = new StringBuffer("Hello");

    //     sb.append(" Java");
    //     sb.insert(5, " World");
    //     sb.reverse();

    //     System.out.println(sb);
//     }
// }

//Why is StringBuffer thread-safe
//suppose two threads are accessing the same StringBuffer object
//StringBuffer's synchronized methods help ensure that only one thread at a time executes a particular synchronized method on that object
// class MyThread extends Thread {

//     StringBuffer sb;

//     MyThread(StringBuffer sb) {
//         this.sb = sb;
//     }

//     public void run() {
//         sb.append(" Java");
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         StringBuffer sb = new StringBuffer("Hello");

//         MyThread t1 = new MyThread(sb);
//         MyThread t2 = new MyThread(sb);

//         t1.start();
//         t2.start();
//     }
// }