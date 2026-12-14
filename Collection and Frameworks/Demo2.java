//ArrayList is a resizable array implementation of the list interface
//it can grow or shrink dynamically
import java.util.*;
public class Demo2{
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(30);
        numbers.add(89);

        System.out.println(numbers);
    }
}
//characterstics 
//maintain insertion order
//allows duplicate element
//allows null elements
//support index based access
//not synchornised by default
//automatically grows when neccesary

//How does ArrayList works internally
//arraylist uses a dynamically resizable array