//Vector and Stack in java
//Vector is a dynamic array similar to ArrayList
//The main differance is ArrayList is not synchornized vector is synchornized


import java.util.Vector;

public class Demo4 {
    public static void main(String[] args) {

        Vector<Integer> v = new Vector<>();

        v.add(10);
        v.add(20);
        v.add(30);

        System.out.println(v);
    }
}

// Important Vector methods
// Method	Purpose
// add()	Adds an element
// addElement()	Adds an element (legacy API)
// get()	Retrieves an element
// remove()	Removes an element
// firstElement()	Returns first element
// lastElement()	Returns last element
// capacity()	Returns current capacity
// size()	Returns number of elements

// - Size = Number of elements currently stored.
// - Capacity = Total number of elements the internal array can hold without growing.
// By default, a Vector starts with capacity 10.

// When it needs to grow, its capacity normally doubles.

// You can also specify the initial capacity:
// Vector<Integer> v = new Vector<>(5);



// Part 2: Stack
// 1. What is Stack?
// A Stack is a linear data structure that follows:
// LIFO — Last In, First Out
// The element inserted last is removed first.

// Think of a stack of plates: you put a plate on top and remove the top plate first.
// 2. Creating a Stack in Java
// Java provides a Stack class that extends Vector.
// import java.util.Stack;

// public class Main {
//     public static void main(String[] args) {

//         Stack<Integer> st = new Stack<>();

//         st.push(10);
//         st.push(20);
//         st.push(30);

//         System.out.println(st);
//     }
// }


// Output:
// [10, 20, 30]


// The top element is 30.
// 3. Important Stack methods
// Method	Purpose
// push(x)	Inserts element at the top
// pop()	Removes and returns top element
// peek()	Returns top element without removing it
// empty()	Checks whether stack is empty
// search(x)	Returns 1-based position from the top

// Example:
// import java.util.Stack;

// public class Main {
//     public static void main(String[] args) {

//         Stack<Integer> st = new Stack<>();

//         st.push(10);
//         st.push(20);
//         st.push(30);

//         System.out.println(st.peek());
//         System.out.println(st.pop());
//         System.out.println(st.peek());
//         System.out.println(st);
//     }
// }


// Output:
// 30
// 30
// 20
// [10, 20]


// Remember:
// - peek() only observes the top element.
// - pop() removes the top element.
// 4. Internal working of Stack
// Initially:
// After push(10), push(20), push(30)
// 30

// 20

// 10

// Stack
// TOP → 30
// Last inserted
// 20
// 10
// Bottom


// When we execute pop(), 30 is removed first.
// 5. Stack overflow and underflow
// - Overflow: Trying to insert an element when a fixed-size stack is full.
// - Underflow: Trying to remove an element when the stack is empty.
// In Java's Stack, which grows dynamically, traditional fixed-capacity overflow is not normally encountered. Calling pop() on an empty Stack throws EmptyStackException.

// Part 3: ArrayList vs Vector vs Stack
// Feature	ArrayList	Vector	Stack
// Internal structure	Dynamic array	Dynamic array	Extends Vector
// Synchronized	No	Yes	Yes, inherited methods
// Access by index	O(1)	O(1)	O(1)
// Main purpose	General-purpose list	Legacy synchronized list	LIFO operations
// Insertion at end	Amortized O(1)	Amortized O(1)	O(1) amortized

// Important interview point: Java's Stack is considered a legacy class. For modern stack operations, ArrayDeque is gene