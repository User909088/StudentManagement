package spring.dev;
import java.util.HashMap;

public class StudentManagement {
    HashMap<Integer,Student> students = new HashMap<Integer,Student>();

    public Student getStudent(int id) { return students.get(id); }

    public void  addStudent(Student student) {students.put(student.getId(), student);}

    public void removeStudent(int id) {students.remove(id);}

    public void updateStudent(int id, String name, int age, int grade) {Student s = students.get(id);

        if (s != null) {
         s.setAge(age);
         s.setName(name);
         s.setGrade(grade);
        }

    }

    public void viewAllStudents() {
        for (Student s : students.values()) {
            System.out.println("List: " + s);
        }
    }


}
