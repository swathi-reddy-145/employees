package com.kodnest.employees;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
	
	static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    static Scanner scan = new Scanner(System.in);
    static boolean stop = false;
	public static void main(String[] args) {
    	System.out.println("welcome to employee management system");
    	while(true) {
    	System.out.println("PRESS 1-> AddEmployee");
    	System.out.println("PRESS 2-> GetEmployee");
    	System.out.println("PRESS 3-> DeleteEmployee");
    	System.out.println("PRESS 4-> UpdateEmployee");
    	System.out.println("PRESS other-> Exit");
    	int ch = scan.nextInt();
    	
    	switch(ch) {
    	case 1 : addEmployee();
    	break;
    	case 2 : getEmployee();
    	break;
    	case 3 : deleteEmployee();
    	break;
    	case 4 : updateEmployee();
    	break;
    	default:System.out.println("thanks for using employee managenemnt");
    	stop = true;
    	break;
    	}
    	if(stop) {
    		break;
    	}
    	else {
    		continue;
    	}
    	};
    	factory.close();
    	scan.close();
    	
    }
     public static void addEmployee() {
    	 Session session = factory.openSession();
    	 Transaction transaction = session.beginTransaction();
    	 System.out.println("enter employee name,salary,email");
    	 employee employees = new employee(scan.next(),scan.nextInt(),scan.next());
    	session.persist(employees);
    	transaction.commit();
    	session.close();
    	
    }
     public static void getEmployee() {
    	 Session session = factory.openSession();
    	 Transaction transaction = session.beginTransaction();
    	 System.out.println("enter employee id");
    	 int id = scan.nextInt();
    	 employee obj = session.get(employee.class,id);
    	 if(obj != null) {
    		System.out.println(obj);
    	 } else {
    		 System.out.println("employee with id:"+id+"doesnotExis");
    	 }
    	 transaction.commit();
    	 session.close();
    	 
     }
     public static  void deleteEmployee() {
    	 Session session = factory.openSession();
    	 Transaction transaction = session.beginTransaction();
    	 System.out.println("enter employee id");
    	 int id = scan.nextInt();
    	 employee obj = session.get(employee.class,id);
    	 if(obj != null) {
    		session.remove(obj);
    		System.out.println("employee with id:"+id+"deleted successfully");
    		
    	 } else {
    		 System.out.println("employee with id:"+id+"doesnotExis");
    	 }
    	 transaction.commit();
    	 session.close();
    	 
     }
     public static void updateEmployee() {
    	 Session session = factory.openSession();
    	 Transaction transaction = session.beginTransaction();
    	 System.out.println("enter employee id");
    	 int id = scan.nextInt();
    	 employee obj = session.get(employee.class,id);
    	 if(obj != null) {
    		System.out.println("enter new name,salary and email");
    		obj.setName(scan.next());
    		obj.setSalary(scan.nextInt());
    		obj.setEmail(scan.next());
    		
    		session.persist(obj);
    		System.out.println("employee updated successfully");
    		
    		
    	 } else {
    		 System.out.println("employee with id:"+id+"doesnotExis");
    	 }
    	 transaction.commit();
    	 session.close();
     }
     
    
}