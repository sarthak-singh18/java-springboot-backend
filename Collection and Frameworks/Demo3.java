//A lineear data strucuture where elements are stored in a separte objects called nodes
//unlike an ArrayList elements are not stored in a continous memeory block 
import java.util.*;
public class Demo3 {
    public static void main(String[] args) {
        LinkedList<Integer>list= new LinkedList<>();
        list.add(20);
        list.add(40);
        list.add(90);

        System.out.println(list);
    }
}
//Important methods
//add(element) Adds elements at the end
//addFirst(element) Adds element at the beginning
//addLast(element) Adds element at the end
//get(index) Retrieves element
//getFirst() Retrieves first element
//getLast() Retrieves last element
//remove() Remove first element
//removeFirst() Remove first element
//removeLast() Remove last element
//contains(element) check whether element exists


// import java.util.LinkedList;

// public class Demo3 {
//     public static void main(String[] args) {

//         LinkedList<Integer> list = new LinkedList<>();

//         list.add(10);
//         list.add(20);
//         list.add(30);

//         list.addFirst(5);
//         list.addLast(40);

//         list.removeFirst();
//         list.removeLast();

//         System.out.println(list);
//     }
// }