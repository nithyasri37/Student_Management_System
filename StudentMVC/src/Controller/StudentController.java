package Controller;

import java.util.HashMap;
import java.util.Map;
import Model.Student;
import View.StudentView;

public class StudentController {
    private Map<String, Student> studentMap = new HashMap<>();
    private StudentView view;

    public StudentController(StudentView view) {
        this.view = view;
    }

    public void addStudent(Student student) {
        studentMap.put(student.getRollNo(), student);
    }

    public void displayStudentByRollNo(String rollNo) {
        Student student = studentMap.get(rollNo);
        if (student != null) {
            view.printStudentDetails(student);
        } else {
            view.printNotFound(rollNo);
        }
    }
}
