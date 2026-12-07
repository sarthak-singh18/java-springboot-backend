import java.util.Random;
public class Random_number4 {
    public static void main(String[] args){
        Random random=new Random(); 

        int number;

        number=random.nextInt(1,8);//second num is exlusice first no is inclusice

        System.out.println(number);

    }
}
