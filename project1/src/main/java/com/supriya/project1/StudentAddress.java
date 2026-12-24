package com.supriya.project1;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class StudentAddress {

	public static void main(String[] args) {
		 ClassPathXmlApplicationContext context =
	                new ClassPathXmlApplicationContext("beans.xml");

	        Student student = context.getBean("student", Student.class);

	        student.show();
 
	        context.close();
	}

}
