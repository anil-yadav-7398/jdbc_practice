package com.example.dbms.dbpractice;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.example.dbms.dbpractice.Entities.Student;
import com.example.dbms.dbpractice.Dao.StudentImpl;

public class DbpracticeApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbpracticeApplication.class, args);
		System.out.println("started......................................................");
		ApplicationContext context = new ClassPathXmlApplicationContext("dbconfig.xml");
		StudentImpl studentDao = context.getBean("impl", StudentImpl.class);
		Scanner sc = new Scanner(System.in);
		System.out.println(
				"Please Select \n 1.add Student 2.Update Student  3.Delete Student  4.show Single Student ,5 show all Student");
		int choise = sc.nextInt();

		switch (choise) {
			case 1:
				try {
					System.out.println("Enter the id:");
					int id = sc.nextInt();
					System.out.println("Enter the name:");
					String name = sc.next();
					System.out.println("Enter the  address");
					String address = sc.next();
					System.out.println("successfully inserted vaulues");
					// Create a Student object and set its properties
					Student student = new Student();
					student.setId(id);
					student.setName(name);
					student.setAddress(address);
					// Use the DAO to insert the student (adjust method name if different)
					studentDao.insert(student);
					break;
				} catch (Exception e) {
					System.out.println(" is no exists" + e);
				}
			case 2:
				try {
					System.out.println("Enter the new name:");
					String updateName = sc.next();
					System.out.println("Enter the   new address");
					String updateAddress = sc.next();
					System.out.println("Enter the old id:");
					int updateId = sc.nextInt();
					System.out.println("successfully update");

					// Create a Student object and set its properties
					Student updatestudent = new Student();
					updatestudent.setId(updateId);
					updatestudent.setName(updateName);
					updatestudent.setAddress(updateAddress);
					// Use the DAO to insert the student (adjust method name if different)
					studentDao.update(updatestudent);

					break;

				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("is not update in the not found id   :" + e);
				}
			case 3:
				try {
					System.out.println("Enter delete id:");
					int deleteid = sc.nextInt();

					System.out.println("successfully deleted");

					// Create a Student object and set its properties
					Student deletestudent = new Student();
					deletestudent.setId(deleteid);

					// Use the DAO to insert the student (adjust method name if different)
					studentDao.delete(deletestudent);

					break;
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Not fount id     :" + e);
				}
			case 4:
				try {
					System.out.println("Enter the id then show data:");
					int fetch = sc.nextInt();
					Student showstudent = studentDao.getStudent(fetch);
					// Use the DAO to insert the student (adjust method name if different)
					System.out.println(showstudent);
					break;
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("empty     :" + e);
				}
			case 5:
				try {
					System.out.println("Show all record :");
					List<Student> students = studentDao.getAllStudent();
					for (Student s : students) {
						System.out.println(s);
					}

				} catch (Exception e) {
					System.out.println("no record  :" + e);
				}
				break;
			default:
				System.out.println("invailid choice");
				break;
		}

		sc.close();
	}

}