import java.util.Scanner;
public class input3 {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Enter your age: ");
        int age=scanner.nextInt();

        System.out.println("hello "+name);
        System.out.println("i am "+age+"year old");

        scanner.close();

    }
    
}
