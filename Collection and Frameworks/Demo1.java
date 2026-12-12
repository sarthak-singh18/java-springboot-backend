//Java collection framework is a set of interfaces and classes used to store manage and manipulates groups of ibjects
//In simple word instead of creating multiple variable to store the data we can use collectioin to manage multiple element efficiently
//For example suppose you want to store the marks of five students
//without collection int m1=90 int m2=90 ... int m5-89;
//using ArrayList;
// import java.util.ArrayList;
// public class Demo1{
//     public static void main(String[] args) {
//         ArrayList<Integer>marks=new ArrayList<>();
//         marks.add(80);
//         marks.add(90);
//         marks.add(80);
//         marks.add(87);
//         marks.add(67);

//         System.out.println(marks);
//     }
// }

//Why do we need Collections?
//Array have some limitation 
// Arrays	                                    Collections
// Fixed size	                        Dynamic size (for common implementations)
// Limited built-in operations      	Many built-in methods
// Can store primitives and objects	   Store objects (primitives use wrapper classes)
// Manual resizing                  	Automatic resizing where supported
// Limited data structures	            List, Set, Queue, Map

//Collection Framewrok heirachy

//A.List Interface
//A list store elements in an orderd sequence
//Features
//Maintans insertion order
//Allows duplicate elements
//Support index based access
// Implementations:
// Class	Main characteristic
// ArrayList	Dynamic array
// LinkedList	Doubly linked list
// Vector	Synchronized dynamic array
// Stack	Legacy LIFO stack

// import java.util.*;
// public class Demo1{
//     public static void main(String[] args) {
//         List<String> names=new ArrayList<>();
//         names.add("Sarthak");
//         names.add("Virat");
//         names.add("Thala");
//         names.add("KLR");

//         System.out.println(names);
//     }
// }


//Set Interface
//A set stores unique elements
//Features
//does not allow duplicate elements
//usually does not provide index-based access
//ordering depends on implementation
//Class	Main characteristic
// HashSet	No guaranteed iteration order
// LinkedHashSet	Maintains insertion order
// TreeSet	Maintains sorted order

import java.util.*;
// class Demo1{
//     public static void main(String[] args) {
//         Set<Integer> numbers=new HashSet<>();
//         numbers.add(10);
//         numbers.add(10);
//         numbers.add(89);
//         numbers.add(23);

//         System.out.println(numbers);
//     }
// }

//o/p  [23, 89, 10] iteration order is not gauranted

//C.Queue Interface
//A queue is generally used to process elements in FIFO order
//Linked list priorityqueue ArrayDeque

// class Demo1{
//     public static void main(String[] args) {
//         Queue<Integer> q= new LinkedList<Integer>() ;
//             q.offer(10);
//             q.offer(20);
//             q.offer(30);

//             System.out.println(q.poll());
//             System.out.println(q);
        
//     }
// }

//D.Map Interface
//A map stores data in key value pairs
//features 
//key must be unique
//values can be duplicated
//each key maps to at most one value

//implementations:
// Class	Main characteristic
// HashMap	No guaranteed iteration order
// LinkedHashMap	Maintains iteration order
// TreeMap	Sorts entries by key
// Hashtable	Legacy synchronized Map

// class Demo1{
//     public static void main(String[] args) {
//         Map<Integer,String> students= new HashMap<>();
//          students.put(101, "Sarthak");
//         students.put(102, "Ashish");
//         students.put(103, "Arjun");

//         System.out.println(students);
//     }
// }

//Imporatn interview point
//Map is part of the collections frameworks but map doesnt extend the collection interface
//Collection vs Collections
// Interface	Utility class
// Root interface for List, Set, Queue	Provides utility methods
// Represents a group of objects	Performs operations on collections
// java.util.Collection	java.util.Collections