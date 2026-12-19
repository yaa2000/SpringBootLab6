package ru.yaropolov.MySpringBoot2Dbase.service;

import ru.yaropolov.MySpringBoot2Dbase.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student getStudentById(int id);
    Student saveStudent(Student student);
    void deleteStudent(int id);
}
