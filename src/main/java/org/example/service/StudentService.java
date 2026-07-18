package org.example.service;

import org.example.entity.Student;
import org.example.repository.StudentRepository;

import java.util.List;

public class StudentService {


    StudentRepository studentRepository;

    public StudentService (StudentRepository s){
        this.studentRepository=s;
    }


    public Student createStudent(Student s){
        return studentRepository.save(  s) ;
    }

    public Student readStudent(Long id){
        return  studentRepository.findById(id );
    }

    public List<Student> readAllStudent(){
        return  studentRepository.findAll( );
    }


}
