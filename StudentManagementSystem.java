import java.util.*;

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);


        Student s1 =new Student(2023, "Irin", "Physics");
        Student s2=new Student(2024, "innuM", "Math");
        Student s3=new Student(2025, "Usrat", "Microbiology");
        Student s4=new Student(2026, "Mugdho", "Botany");
        Student s5=new Student(2027, "Ayoishee", "Chemistry");
        Student s6=new Student(2028, "Asshifa", "Zoology");
        Student newstudent = new Student(2000, "Unkown", "Nuclear Science");
        Student duplicate =new Student(2023,"Y","abc");

        //Arraylist
        ArrayList<Student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        students.add(s5);
        students.add(s6);


        //Hashset
        HashSet<Student> courseEnrollment = new HashSet<>();

        courseEnrollment.add(s5);
        courseEnrollment.add(s4);
        courseEnrollment.add(s3);
        courseEnrollment.add(s2);


        //HashMap
        Map<Integer, Student> studentmap = new HashMap<>();
        studentmap.put(s1.getStudentId(), s1);
        studentmap.put(s2.getStudentId(), s2);
        studentmap.put(s3.getStudentId(), s3);
        studentmap.put(s4.getStudentId(), s4);
        studentmap.put(s5.getStudentId(), s5);
        studentmap.put(s6.getStudentId(), s6);


        System.out.println("Showing Arraylist:");
        for (Student s : students) {
            System.out.println(s);
        }


        //add


        students.add(2, newstudent);
        for (Student s : students) {
            System.out.println(s);
        }

        //remove
        students.remove(2);
        for (Student s : students) {
            System.out.println(s);
        }


        //duplicate add
        boolean added=courseEnrollment.add(duplicate);

        if(!added)
        {
            System.out.println("Succesfully added");

        }

        else
            System.out.println("Error");



        for (Student s : students) {
            System.out.println(s);
        }



        //contains
        if (courseEnrollment.contains(newstudent))
            System.out.println("Yes it contains this Student\n " + newstudent);
        else
            System.out.println("It doesn't contains Student ");


        System.out.println(studentmap.get(2030));

    }
}