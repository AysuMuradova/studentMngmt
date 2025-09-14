public class Student  implements Comparable<Student> {

    @Override
    public int compareTo(Student o) {
        return Integer.compare(this.id,o.id);
    }

    private int id;
    private String name;
    private double gpa;

    public Student(int id, String name, double gpa) {
        this.id = id;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

//    @Override
//    public boolean equals(Object o) {
//        Student student = (Student) o;
//        return id == student.id;
//    }
//
//    @Override
//    public int hashCode() {
//        return Integer.hashCode(id);
//    }


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}
