package com.springjdbc.annotation;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.springjdbc.Student;
import com.springjdbc.dao.StudentDao;

public class App {
	
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext cpx = new AnnotationConfigApplicationContext(JdbcConfig.class);
		
		StudentDao studentDao = cpx.getBean("studentDao",StudentDao.class);
		
//		Student student = new Student();
//		student.setId(102);
//		student.setName("ammar ansasri");
//		student.setCity("Mumbai");
//		
//		studentDao.insert(student);
		
		System.out.println(studentDao.getStudents());
		
		
	}

}
