package ru.hogwarts.school.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import ru.hogwarts.school.model.Student;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Service
public class StudentService {
    private final Map<Long, Student> studenthMap = new HashMap<>();
    private long count = 0;

    @PutMapping
    public Student addStudent(Student student){
        student.setId(count++);
        studenthMap.put(student.getId(), student);
        return student;
    }

    @GetMapping
    public Student fiendStudent(long id){
        return studenthMap.get(id);
    }
    @GetMapping
    public Student editStudent(Student student){
        if (!studenthMap.containsKey(student.getId())){
            return null;
        }
        studenthMap.put(student.getId(), student);
        return student;
    }
    @DeleteMapping
    public Student deleteStudent(long id){
        return studenthMap.remove(id);
    }

    public Collection<Student> findByAge(int age) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student : studenthMap.values()) {
            if (student.getAge() == age) {
                result.add(student);
            }
        }
        return result;
    }
}
