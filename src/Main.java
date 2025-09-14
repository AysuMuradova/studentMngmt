import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {

//        Set<Student>students=new HashSet<>();
//        students.add(new Student(101,"Ali",4));
//        students.add(new Student(102,"Vali",2));
//        students.add(new Student(101,"Aysu",3.8));
//
//        System.out.println("Set size: " + students.size());
//        for (Student s : students) {
//            System.out.println(s);
//        }
//
//        Set<Student> students1 = new TreeSet<>();
//
//        students1.add(new Student(101, "Ali", 3.5));
//        students1.add(new Student(102, "Veli", 4.0));
//        students1.add(new Student(101, "Aysu", 3.8));
//        students1.add(new Student(103, "Farid", 3.2));
//
//        System.out.println("Set size: " + students1.size());
//        for (Student s : students1) {
//            System.out.println(s);
//        }
//

        Student s1 = new Student(101, "Ali", 3.5);
        Student s2 = new Student(102, "Veli", 4.0);
        Student s3 = new Student(101, "Aysu", 3.8);
        Student s4 = new Student(103, "Farid", 3.2);

        Set<Student> gpaSet = new TreeSet<>(new StudentGPAComparator());

        gpaSet.add(s1);
        gpaSet.add(s2);
        gpaSet.add(s3);
        gpaSet.add(s4);

        System.out.println("GPA-ya görə azalan sıra:");
        for (Student s : gpaSet) {
            System.out.println(s);
        }



    }
}