package com.example.dbms.dbpractice.Dao;

import java.util.List;

import com.example.dbms.dbpractice.Entities.Student;

public interface StudentImpl {
    public int insert(Student student);

    public int update(Student student);

    public int delete(Student student);

    public Student getStudent(int studentId);

    public List<Student> getAllStudent();
}
