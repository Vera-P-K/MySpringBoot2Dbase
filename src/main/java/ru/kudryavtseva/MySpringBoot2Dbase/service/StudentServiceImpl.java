package ru.kudryavtseva.MySpringBoot2Dbase.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import ru.kudryavtseva.MySpringBoot2Dbase.dao.StudentsDAO;
import ru.kudryavtseva.MySpringBoot2Dbase.entity.Student;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class StudentServiceImpl implements StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private StudentsDAO studentsDAO;

    @Override
    @Transactional
    public List<Student> getAllStudents(){
        log.info("Все студенты показаны ");
        return studentsDAO.getAllStudents();

    }
    @Override
    @Transactional
    public Student getStudent(int id){
        log.info("Показан студент");
        return studentsDAO.getStudent(id);
            }
    @Override
    @Transactional
    public Student saveStudent(Student student){
        log.info("Данные студента сохранены ");
        return studentsDAO.saveStudent(student);
    }

    @Override
    @Transactional
    public void  deleteStudent(int id){
        log.info("Данные студента удалены ");
        return studentsDAO.deleteStudent(id);
    }


}
