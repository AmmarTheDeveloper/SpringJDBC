package com.springjdbc.dao;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.springjdbc.Student;

@Component("studentDao")
public class StudentDaoImpl implements StudentDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public int insert(Student student) {
		
		String query = "insert into student (id,name,city) values(?,?,?)";
		int result = jdbcTemplate.update(query,student.getId(),student.getName(),student.getCity());
		
		return result;
	}
	
	@Override
	public int update(Student student) {
	
		String query = "update student set name = ?, city =? where id = ?";
		int result = jdbcTemplate.update(query,student.getName(),student.getCity(),student.getId());
		return result;
		
	}
	
	@Override
	public int delete(int id) {
		
		String query = "delete from student where id = ?";
		int result = jdbcTemplate.update(query,id);
		
		return result;
	}
	
	@Override
	public Student getStudent(int id) {
		
		try {
			String query = "select * from student where id = ?";
			RowMapper<Student> studentRowMapper = new StudentRowMapper();
			Student student = jdbcTemplate.queryForObject(query,studentRowMapper ,id);
			
			return student;
		}catch(DataAccessException e) { 
			//when no object is found then data access exception is thrown by the queryForObject method
			return null;
		}
	}
	
	@Override
	public List<Student> getStudents() {
		String query = "select * from student";
		List<Student> students = jdbcTemplate.query(query, new StudentRowMapper());
		return students;
	}
	
	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}	
}
