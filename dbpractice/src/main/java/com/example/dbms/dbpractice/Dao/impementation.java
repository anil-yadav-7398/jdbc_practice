package com.example.dbms.dbpractice.Dao;

import org.springframework.jdbc.core.RowMapper;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import com.example.dbms.dbpractice.Entities.Student;

public class impementation implements StudentImpl {
    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insert(Student student) {
        // add student in db
        String query = " insert into stu( id, name,address) values(?,?,?)";
        int r = this.jdbcTemplate.update(query, student.getId(), student.getName(), student.getAddress());

        return r;
    }

    @Override
    public int delete(Student student) {
        // delete id though in student
        String query = " delete from stu where id=?";
        int r = this.jdbcTemplate.update(query, student.getId());

        return r;
    }

    @Override
    public int update(Student student) {
        // update student in id though
        String query = " update stu set name=?,address=? where id=?";
        int r = this.jdbcTemplate.update(query, student.getName(), student.getAddress(), student.getId());

        return r;
    }

    @Override
    public Student getStudent(int studentId) {
        // get single student of id no
        String query = " select * from stu where id=?";
        RowMapper<Student> rowMapper = new RowMapperImp();
        Student student = this.jdbcTemplate.queryForObject(query, rowMapper,
                studentId);
        // anonymous class use in complex but the best practice in anonymouse class
        /*
         * Student student = this.jdbcTemplate.queryForObject(query, new RowMapper() {
         * public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
         * Student student = new Student();
         * student.setId(rs.getInt(1));
         * student.setName(rs.getString(2));
         * student.setAddress(rs.getString(3));
         * return student;
         * }
         * }, studentId);
         */
        return student;
    }

    @Override
    public List<Student> getAllStudent() {
        // get all student
        String query = " select * from stu";

        List<Student> students = this.jdbcTemplate.query(query, new RowMapperImp());
        return students;
    }

}
