package com.sample;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Test {
	public static void main(String[] args) {
		
		Configuration configuration = new Configuration().configure();	
		SessionFactory factory = configuration.buildSessionFactory();
		Session session = factory.openSession();
		Transaction transation =  session.beginTransaction();
		
		Employee employee = new Employee();
		employee.setName("Lokesh");
		employee.setSalary(20000.00);
		employee.setDept("EEE");
		
		session.save(employee);
		
		Student student = new Student();
		student.setName("Lithesh");
		student.setAge(16);
		student.setDept("MPC");
		session.save(student);
		
		
		transation.commit();
		session.close();
		factory.close();
				

	}

}
