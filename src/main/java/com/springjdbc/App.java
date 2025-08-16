package com.springjdbc;

import java.util.Iterator;
import java.util.List;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.springjdbc.dao.StudentDao;

/**
 * Hello world!
 *
 */
public class App 
{
    @SuppressWarnings("resource")
	public static void main( String[] args )
    {
    	ClassPathXmlApplicationContext cpx = new ClassPathXmlApplicationContext("com/springjdbc/cfg.xml");
    	JdbcTemplate template = cpx.getBean("jdbcTemplate",JdbcTemplate.class);
    	
    	createTable(template);    	    	
    	
    	StudentDao studentDao = cpx.getBean("studentDao",StudentDao.class);
    	
//Insert user data

//    	Student st = new Student();
//    	st.setId(101);
//    	st.setName("ammarthedeveloper");
//    	st.setCity("Delhi");
    	
//    	int result = studentDao.insert(st);
    	
//    	System.out.println("Rows inserted: " + result);

    	
//    	for(int i=101;i<=110;i++) {
//    		Student s = new Student();
//    		s.setId(i);
//    		s.setName("Waheed " + i);
//    		s.setCity("Area " + i);
//    		studentDao.insert(s);
//    	}
    	
//update user data
    	
//    	Student st2 = new Student();
//    	st2.setId(101);
//    	st2.setName("Waheed khan");
//    	st2.setCity("Bangali");
//    	
//    	int result = studentDao.update(st2);
//    	
//    	
    	
//    	System.out.println("Rows updated: " + result);
    	
//delete user data
    	
//    	int result = studentDao.delete(101);
//    	System.out.println("Rows deleted: " + result);
    	
//    	Getting specific student
    	
//    	Student student = studentDao.getStudent(101);
//    	System.out.println(student);
    	
    	
// Getting all students  data
    	
//    	List<Student> students = studentDao.getStudents();
//    	
//    	for (Student student : students) {
//			System.out.println(student);
//		}
    	

    }
    
    public static void createTable(JdbcTemplate template) {
    	
    	String query = "CREATE TABLE IF NOT EXISTS student (id int primary key, name varchar(255), city varchar(255))";
    	template.execute(query);
    	System.out.println("---------Table is created if does not exist---------");

    }
}
