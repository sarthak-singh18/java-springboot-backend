// //Create a Student class
// Create a class with:
// - name
// - rollNumber
// - marks
// Create three student objects and print their details.Create a Student class

class Student{
    String name;
    int rollNumber;
    int marks;


    public void display(){
        System.out.println(name + " " + rollNumber + " " + marks);   
     }
    

}
class class1{
    public static void main(String[] args){
        Student s1=new Student();
        s1.name="Sarthak";
        s1.rollNumber=17;
        s1.marks=12;

        Student s2=new Student();
        s2.name="Virat";
        s2.rollNumber=18;
        s2.marks=120;

        Student s3=new Student();
        s3.name="Rohit";
        s3.rollNumber=45;
        s3.marks=264;

        s1.display();
        s2.display();
        s3.display();


    }
}