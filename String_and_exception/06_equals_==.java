// Topic 6: equals() vs == in Java
// This is one of the most frequently asked Core Java interview questions.
// 1. Understanding == operator
// The == operator compares reference identity when used with objects.

// It checks whether two reference variables point to the exact same object.

// Example:
// public class Main {
//     public static void main(String[] args) {

//         String s1 = new String("Java");
//         String s2 = new String("Java");

//         System.out.println(s1 == s2);
//     }
// }


// Output:
// false


// Why?

// Because new creates two separate String objects in heap memory.








// jtcindia.org


// Even though their contents are the same, their references are different.
// 2. Understanding equals() method
// The equals() method checks whether two objects are logically equal.

// For String, it compares the actual character sequences.

// Example:
// public class Main {
//     public static void main(String[] args) {

//         String s1 = new String("Java");
//         String s2 = new String("Java");

//         System.out.println(s1.equals(s2));
//     }
// }


// Output:
// true


// Why?

// Both objects contain the same text: "Java".
// 3. Main difference
// Feature	==	equals()
// Type	Operator	Method
// Compares objects	Reference identity	Logical equality
// Checks content	No	Depends on implementation
// Can be used with primitives	Yes	No
// Can be overridden	No	Yes

// Important: The default implementation of Object.equals() behaves like reference equality. Classes such as String override it to compare content.
// 4. Understand all four cases
// Case 1: String literals
// String a = "Java";
// String b = "Java";

// System.out.println(a == b);
// System.out.println(a.equals(b));


// Output:
// true
// true


// Reason: Both literals refer to the same pooled String object.
// Case 2: Using new
// String a = new String("Java");
// String b = new String("Java");

// System.out.println(a == b);
// System.out.println(a.equals(b));


// Output:
// false
// true


// Reason: Separate objects, same content.
// Case 3: Mixed String creation
// String a = "Java";
// String b = new String("Java");

// System.out.println(a == b);
// System.out.println(a.equals(b));


// Output:
// false
// true


// Case 4: Using intern()
// String a = new String("Java");
// String b = a.intern();
// String c = "Java";

// System.out.println(a == b);
// System.out.println(b == c);


// Output:
// false
// true


// Reason: intern() returns the canonical pooled reference.
// 5. What happens with custom classes?
// This is where the concept becomes more interesting.

// Consider:
// class Student {

//     int id;

//     Student(int id) {
//         this.id = id;
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         Student s1 = new Student(101);
//         Student s2 = new Student(101);

//         System.out.println(s1 == s2);
//         System.out.println(s1.equals(s2));
//     }
// }


// Output:
// false
// false


// Why does equals() also return false?

// Because we haven't overridden the equals() method in our Student class.

// The default Object.equals() checks reference identity.
// How to override equals()
// import java.util.Objects;

// class Student {

//     int id;

//     Student(int id) {
//         this.id = id;
//     }

//     @Override
//     public boolean equals(Object obj) {

//         if (this == obj)
//             return true;

//         if (!(obj instanceof Student))
//             return false;

//         Student other = (Student) obj;

//         return this.id == other.id;
//     }

//     @Override
//     public int hashCode() {
//         return Objects.hash(id);
//     }
// }


// Now:
// Student s1 = new Student(101);
// Student s2 = new Student(101);

// System.out.println(s1 == s2);
// System.out.println(s1.equals(s2));


// Output:
// false
// true


// Interview point: Whenever you override equals(), you should also override hashCode() consistently. This is especially important when objects are used as HashMap keys or HashSet elements.
// 6. Common interview questions
// Q1. Can we override == in Java?

// No. Operators cannot be overridden in Java.

// Q2. Can we override equals()?

// Yes. It is a method inherited from the Object class.

// Q3. Why does String override equals()?

// To compare character content instead of object references.

// Q4. What is the difference between == and equals() for primitives?

// == compares primitive values. equals() cannot be directly called on primitive variables.

// Q5. Why override hashCode() when overriding equals()?

// Equal objects must produce equal hash codes. Otherwise, hash-based collections may behave incorrectly.