package ru.kudryavtseva.MySpringBoot2Dbase.dao;

import org.springframework.stereotype.Repository;
import ru.kudryavtseva.MySpringBoot2Dbase.entity.Student;

import java.util.List;


@Repository
public interface StudentsDAO {

    List<Student> getAllStudents();

    Student saveStudent(Student student);

    Student getStudent(int id);

    void deleteStudent(int id);


}
