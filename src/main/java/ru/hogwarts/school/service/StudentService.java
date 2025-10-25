package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import ru.hogwarts.school.model.Student;
import ru.hogwarts.school.repository.StudentRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PutMapping
    public Student addStudent(Student student){
       return studentRepository.save(student);

    }

    @GetMapping
    public Student fiendStudent(long id){
        return studentRepository.getReferenceById(id);
    }
    @GetMapping
    public Student editStudent(Student student){
        if (!studentRepository.existsById(student.getId())){
            return null;
        }
        studentRepository.save(student);
        return student;
    }
    @DeleteMapping
    public void deleteStudent(long id){
        studentRepository.deleteById(id);
    }

    public Collection<Student> findByAge(int age) {
        return studentRepository.findByAge(age);
    }
    public Collection<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}
