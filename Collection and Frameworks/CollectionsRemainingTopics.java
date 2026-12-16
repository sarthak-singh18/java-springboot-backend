
import java.util.*;

// ============================================================
// PHASE 4: COLLECTIONS AND GENERICS
// Topics 5 to 16
// ============================================================

public class CollectionsRemainingTopics {

    public static void main(String[] args) {

        hashSetDemo();
        treeSetDemo();
        hashMapDemo();
        linkedHashMapDemo();
        treeMapDemo();
        hashTableDemo();
        queueAndDequeDemo();
        priorityQueueDemo();
        iteratorDemo();
        listIteratorDemo();
        comparableDemo();
        comparatorDemo();
        hashMapInternalWorkingDemo();
        equalsHashCodeDemo();
        genericsDemo();
    }


    // ========================================================
    // TOPIC 5: HASHSET AND LINKEDHASHSET
    // ========================================================

    static void hashSetDemo() {

        System.out.println("\n--- HASHSET ---");

        // HashSet stores unique elements.
        // Duplicate elements are automatically ignored.
        // It does not guarantee insertion order.

        HashSet<Integer> set = new HashSet<>();

        set.add(10);
        set.add(20);
        set.add(30);
        set.add(10); // Duplicate: ignored

        System.out.println(set);

        // Check whether an element exists
        System.out.println(set.contains(20));

        // Remove an element
        set.remove(30);

        System.out.println(set);


        // LinkedHashSet:
        // Maintains insertion order.
        // Also stores only unique elements.

        System.out.println("\n--- LINKEDHASHSET ---");

        LinkedHashSet<Integer> linkedSet = new LinkedHashSet<>();

        linkedSet.add(30);
        linkedSet.add(10);
        linkedSet.add(20);
        linkedSet.add(10);

        // Output: [30, 10, 20]
        System.out.println(linkedSet);
    }


    // ========================================================
    // TOPIC 6: TREESET
    // ========================================================

    static void treeSetDemo() {

        System.out.println("\n--- TREESET ---");

        // TreeSet stores unique elements in sorted order.
        // Internally uses a Red-Black Tree.
        // Operations generally take O(log n).

        TreeSet<Integer> set = new TreeSet<>();

        set.add(50);
        set.add(10);
        set.add(40);
        set.add(20);
        set.add(10);

        // Output: [10, 20, 40, 50]
        System.out.println(set);

        // First and last elements
        System.out.println(set.first());
        System.out.println(set.last());

        // Smallest element greater than or equal to 25
        System.out.println(set.ceiling(25));

        // Largest element smaller than or equal to 25
        System.out.println(set.floor(25));

        // Elements smaller than 40
        System.out.println(set.headSet(40));

        // Elements greater than or equal to 20
        System.out.println(set.tailSet(20));
    }


    // ========================================================
    // TOPIC 7: HASHMAP AND LINKEDHASHMAP
    // ========================================================

    static void hashMapDemo() {

        System.out.println("\n--- HASHMAP ---");

        // HashMap stores data in key-value pairs.
        // Keys must be unique.
        // Values can be duplicated.
        // Allows one null key and multiple null values.
        // Does not guarantee insertion order.

        HashMap<Integer, String> map = new HashMap<>();

        map.put(1, "Sarthak");
        map.put(2, "Ashish");
        map.put(3, "Raina");

        // Duplicate key updates its value
        map.put(1, "Rahul");

        System.out.println(map);

        // Access value using key
        System.out.println(map.get(2));

        // Check key
        System.out.println(map.containsKey(1));

        // Check value
        System.out.println(map.containsValue("Ashish"));

        // Remove entry
        map.remove(3);

        // Iterate through key-value pairs
        for (Map.Entry<Integer, String> entry : map.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }


        // Useful methods

        map.putIfAbsent(4, "Aman");

        // If key 1 exists, return its value.
        // Otherwise return "Not Found".
        System.out.println(map.getOrDefault(1, "Not Found"));
    }


    static void linkedHashMapDemo() {

        System.out.println("\n--- LINKEDHASHMAP ---");

        // LinkedHashMap maintains insertion order.
        // Otherwise, it behaves similarly to HashMap.

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(3, "Java");
        map.put(1, "Python");
        map.put(2, "C++");

        // Output follows insertion order
        System.out.println(map);
    }


    // ========================================================
    // TOPIC 8: TREEMAP
    // ========================================================

    static void treeMapDemo() {

        System.out.println("\n--- TREEMAP ---");

        // TreeMap stores key-value pairs in sorted key order.
        // Internally uses a Red-Black Tree.
        // Operations generally take O(log n).
        // Does not allow null keys with natural ordering.

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(30, "Java");
        map.put(10, "Python");
        map.put(20, "C++");

        // Sorted by keys
        System.out.println(map);

        System.out.println(map.firstKey());
        System.out.println(map.lastKey());

        // Smallest key greater than or equal to 15
        System.out.println(map.ceilingKey(15));

        // Largest key smaller than or equal to 25
        System.out.println(map.floorKey(25));

        // Entries with keys less than 30
        System.out.println(map.headMap(30));
    }


    // ========================================================
    // TOPIC 9: HASHTABLE
    // ========================================================

    static void hashTableDemo() {

        System.out.println("\n--- HASHTABLE ---");

        // Hashtable is a legacy synchronized Map.
        // Does not allow null keys or null values.
        // Does not guarantee insertion order.

        Hashtable<Integer, String> table = new Hashtable<>();

        table.put(1, "Java");
        table.put(2, "Python");
        table.put(3, "C++");

        System.out.println(table);

        System.out.println(table.get(2));

        table.remove(3);

        System.out.println(table);

        // Hashtable methods are synchronized.
        // For modern concurrent applications,
        // ConcurrentHashMap is usually preferred.
    }


    // ========================================================
    // TOPIC 10: QUEUE AND DEQUE
    // ========================================================

    static void queueAndDequeDemo() {

        System.out.println("\n--- QUEUE ---");

        // Queue generally follows FIFO:
        // First In, First Out.

        Queue<Integer> queue = new LinkedList<>();

        queue.offer(10);
        queue.offer(20);
        queue.offer(30);

        System.out.println(queue);

        // Returns first element without removing it
        System.out.println(queue.peek());

        // Removes and returns first element
        System.out.println(queue.poll());

        System.out.println(queue);


        System.out.println("\n--- DEQUE ---");

        // Deque = Double Ended Queue.
        // Insertion and deletion are possible at both ends.

        Deque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(10);
        deque.addLast(20);
        deque.addFirst(5);
        deque.addLast(30);

        System.out.println(deque);

        // Remove from both ends
        deque.removeFirst();
        deque.removeLast();

        System.out.println(deque);

        // ArrayDeque does not allow null elements.
    }


    // ========================================================
    // TOPIC 11: PRIORITYQUEUE
    // ========================================================

    static void priorityQueueDemo() {

        System.out.println("\n--- PRIORITY QUEUE ---");

        // PriorityQueue processes elements according to priority.
        // By default, the smallest element has highest priority.
        // Internally uses a binary heap.
        // Iterating over it does NOT guarantee sorted order.

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(40);
        pq.offer(10);
        pq.offer(30);
        pq.offer(20);

        System.out.println(pq.peek());

        // Poll elements to retrieve them in priority order
        while (!pq.isEmpty()) {

            System.out.println(pq.poll());
        }


        // Max Heap: Largest element has highest priority

        PriorityQueue<Integer> maxHeap =
            new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.offer(10);
        maxHeap.offer(50);
        maxHeap.offer(30);

        System.out.println("Max: " + maxHeap.poll());
    }


    // ========================================================
    // TOPIC 12: ITERATOR AND LISTITERATOR
    // ========================================================

    static void iteratorDemo() {

        System.out.println("\n--- ITERATOR ---");

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        // Iterator moves in the forward direction.

        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {

            int value = it.next();

            System.out.println(value);

            // Safe removal during iteration
            if (value == 20) {
                it.remove();
            }
        }

        System.out.println("After removal: " + list);
    }


    static void listIteratorDemo() {

        System.out.println("\n--- LISTITERATOR ---");

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);

        ListIterator<Integer> it = list.listIterator();

        // Forward traversal
        while (it.hasNext()) {

            System.out.println("Forward: " + it.next());
        }

        // Backward traversal
        while (it.hasPrevious()) {

            System.out.println("Backward: " + it.previous());
        }

        // ListIterator can also modify elements.
        it = list.listIterator();

        while (it.hasNext()) {

            int value = it.next();

            if (value == 20) {
                it.set(200);
            }
        }

        System.out.println(list);
    }


    // ========================================================
    // TOPIC 13: COMPARABLE
    // ========================================================

    // Comparable defines the natural ordering of objects.
    // The class itself implements Comparable.

    static class Student implements Comparable<Student> {

        int marks;
        String name;

        Student(int marks, String name) {

            this.marks = marks;
            this.name = name;
        }

        @Override
        public int compareTo(Student other) {

            // Ascending order of marks
            return Integer.compare(this.marks, other.marks);
        }

        @Override
        public String toString() {

            return name + " : " + marks;
        }
    }


    static void comparableDemo() {

        System.out.println("\n--- COMPARABLE ---");

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(80, "Aman"));
        students.add(new Student(95, "Sarthak"));
        students.add(new Student(70, "Rahul"));

        // Uses compareTo() for sorting
        Collections.sort(students);

        System.out.println(students);
    }


    // ========================================================
    // TOPIC 13: COMPARATOR
    // ========================================================

    static void comparatorDemo() {

        System.out.println("\n--- COMPARATOR ---");

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(80, "Aman"));
        students.add(new Student(95, "Sarthak"));
        students.add(new Student(70, "Rahul"));

        // Comparator provides external/custom sorting logic.
        // Sort by name instead of marks.

        Comparator<Student> byName =
            Comparator.comparing(student -> student.name);

        students.sort(byName);

        System.out.println(students);

        // Sort by marks in descending order
        students.sort(
            Comparator.comparingInt(
                (Student student) -> student.marks
            ).reversed()
        );

        System.out.println(students);
    }


    // ========================================================
    // TOPIC 14: HASHMAP INTERNAL WORKING
    // ========================================================

    static void hashMapInternalWorkingDemo() {

        System.out.println("\n--- HASHMAP INTERNAL WORKING ---");

        HashMap<String, Integer> map = new HashMap<>();

        map.put("Java", 90);
        map.put("Python", 85);

        /*
         HOW HASHMAP WORKS:

         1. When put(key, value) is called,
            HashMap calculates the key's hash.

         2. It uses the hash to calculate a bucket index.

         3. It checks the bucket for an existing key.

         4. If the key already exists, its value is updated.

         5. Otherwise, a new entry is inserted.

         6. If multiple keys reach the same bucket,
            a collision occurs.

         7. Collisions are handled using linked nodes.
            In sufficiently large collision bins,
            Java can use a Red-Black Tree.

         8. When the map becomes sufficiently full,
            it resizes and redistributes entries.

         Default initial capacity: 16
         Default load factor: 0.75

         These are implementation details of standard
         Java HashMap, not rules for every Map.
        */

        System.out.println(map.get("Java"));
        System.out.println(map);
    }


    // ========================================================
    // TOPIC 15: EQUALS() AND HASHCODE() CONTRACT
    // ========================================================

    static class Employee {

        int id;
        String name;

        Employee(int id, String name) {

            this.id = id;
            this.name = name;
        }

        // equals() checks logical equality.
        @Override
        public boolean equals(Object obj) {

            if (this == obj) {
                return true;
            }

            if (!(obj instanceof Employee)) {
                return false;
            }

            Employee other = (Employee) obj;

            return this.id == other.id;
        }


        // hashCode() generates a hash value.
        @Override
        public int hashCode() {

            return Objects.hash(id);
        }
    }


    static void equalsHashCodeDemo() {

        System.out.println("\n--- EQUALS AND HASHCODE ---");

        Employee e1 = new Employee(101, "Sarthak");

        Employee e2 = new Employee(101, "Rahul");

        // Same ID means logically equal in this example.
        System.out.println(e1.equals(e2));

        // Equal objects must have equal hash codes.
        System.out.println(e1.hashCode() == e2.hashCode());


        // HashSet uses hashCode() and equals()
        // to identify duplicate objects.

        HashSet<Employee> employees = new HashSet<>();

        employees.add(e1);
        employees.add(e2);

        System.out.println("Set size: " + employees.size());

        // Expected size: 1
    }


    // ========================================================
    // TOPIC 16: GENERICS AND WILDCARDS
    // ========================================================

    static void genericsDemo() {

        System.out.println("\n--- GENERICS ---");

        // Generics provide compile-time type safety.
        // Here, only String values are allowed.

        ArrayList<String> names = new ArrayList<>();

        names.add("Sarthak");
        names.add("Ashish");

        // names.add(100); // Compile-time error

        System.out.println(names);


        // Generic class example

        Box<Integer> integerBox = new Box<>(100);

        Box<String> stringBox = new Box<>("Java");

        System.out.println(integerBox.getValue());

        System.out.println(stringBox.getValue());


        // Upper bounded wildcard:
        // ? extends Number means Number or its subclasses.
        // Useful for reading numeric values.

        List<Integer> numbers = Arrays.asList(10, 20, 30);

        printNumbers(numbers);


        // Lower bounded wildcard:
        // ? super Integer means Integer or its superclasses.
        // Useful for adding Integer values.

        List<Number> numberList = new ArrayList<>();

        addIntegers(numberList);

        System.out.println(numberList);
    }


    // Generic class
    static class Box<T> {

        private T value;

        Box(T value) {

            this.value = value;
        }

        T getValue() {

            return value;
        }
    }


    // Upper bounded wildcard
    static void printNumbers(List<? extends Number> list) {

        for (Number num : list) {

            System.out.println(num);
        }
    }


    // Lower bounded wildcard
    static void addIntegers(List<? super Integer> list) {

        list.add(10);
        list.add(20);
        list.add(30);
    }

}

//#done
