import java.util.Comparator;

public class StudentGPAComparator implements Comparator<Student> {
    //@Override
//    public int compare(Student o1, Student o2) {
//
//        if (o1.getGpa()>o2.getGpa()){
//            return  -1;
//        }
//        else if (o1.getGpa()<o2.getGpa()){
//            return  1;
//        }
//       else  return Integer.compare(o1.getId(), o2.getId());
//
//    }
    @Override
    public int compare(Student s1, Student s2) {
        int result = Integer.compare(s1.getId(), s2.getId());
        if (result == 0) {
            result = Double.compare(s1.getGpa(), s2.getGpa());
        }
        return result;
    }



}
