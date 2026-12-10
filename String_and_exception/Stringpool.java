//String pool is a special storage area within the jvm heap where java maintains canonical String objects
//it purppse is to avoid creating duplicate String objexts unnecasrily

// public class Stringpool {
//     public static void main(String[] args) {
//         // String s1="Java";
//         // String s2="Java";
//         // System.out.println(s1==s2);
//     }
    
// }
//OP true
//why? becuase both refrences point to the same string object in the string pool

//what happen when we use new keywords
// public class Stringpool{
//     public static void main(String[] args) {
//          String s1 = "Java";
//          String s2 = new String("Java");

//          System.out.println(s1 == s2);
//          System.out.println(s1.equals(s2));
//     }
// }
//o/p false true
//understand the differnce
//s1 points to the pooled String
//s2 points to a separte string object created using new 
//both object contains the same text

//Differnce between == and equals()
//== whether refrence points to the same objects
//equals() whether strings contents are equal

//For String content comparison, generally use equals(), not ==.

//What is String Interning
//String interning means obtaining the canonical pooled string object for a given string value
//java provide the intern() method for this
//public class Main {
//     public static void main(String[] args) {

//         String s1 = new String("Java");
//         String s2 = s1.intern();

//         String s3 = "Java";

//         System.out.println(s1 == s2);
//         System.out.println(s2 == s3);
//     }
// }

//op flase true
// xplanation:
// - s1 references the separately created object.
// - s2 references the canonical pooled object returned by intern().
// - s3 references the same pooled object.