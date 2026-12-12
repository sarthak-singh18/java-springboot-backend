public class Demo3 {
    public static void main(String[] args) {
        Box<Integer> b1=new Box<>(10);//type argument
        System.out.println(b1.getValue());

        Box <String> b2=new Box<>("Sathka");
        System.out.println(b2.getValue());

         Box <Boolean> b3=new Box<>(true);
        System.out.println(b3.getValue());
    }
}
//genrics
class Box<T> {//type parameter
    private T value;

    Box(T value) {
        this.value = value;
    }

    public T getValue() {
        return this.value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}