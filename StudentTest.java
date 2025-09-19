public class StudentTest {
    public static void main(String[] args) {
     
        Student s1 = new Student();

      
        Date d2 = new Date(15, 5, 2002);
        Student s2 = new Student("Ali Khan", "Male", d2, "Lahore");

       
        Date d3 = new Date(20, 10, 2001);
        Student s3 = new Student("SP25-BCS-999", "Sara Ahmed", "Female", d3, "Karachi");

 
        Student s4 = new Student(s2);

  
        System.out.println("---- Student 1 ----\n" + s1);
        System.out.println("---- Student 2 ----\n" + s2);
        System.out.println("---- Student 3 ----\n" + s3);
        System.out.println("---- Student 4 (Copy of Student 2) ----\n" + s4);

        System.out.println("Comparing Student 2 and Student 4: " + s2.equals(s4));
        System.out.println("Comparing Student 1 and Student 2: " + s1.equals(s2));
    }
}