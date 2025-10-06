package com.example.demo;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class serviveimp implements service {
     @Autowired
	 private repository repo;
	Scanner sc =new Scanner (System.in);
	public void savestudent() {
		  student s=new student();
		  System.out.println("Enter Student Name");
		  s.setName(sc.next());
		  System.out.println("Enter Student Phone Number");
		  s.setPhone(sc.nextLong());
		  System.out.println("Enter Address Of Student");
		  s.setAddr(sc.next());
		  repo.save(s);
		  System.out.println("                                                  ");
		  System.out.println("Student successfully Registered with Id = "+ s.getSid());
			System.out.println("-----------------------------------------------------");	  
	}
	@Override
	public void findstudentrecord() {
		System.out.println("Enter Student Id");
		Optional<student> opt = repo.findById(sc.nextLong());
		if (opt.isPresent()) {
			student student = opt.get();
			System.out.println("------------------------------------");
			System.out.println("------ Student Details Are ---------");
			System.out.println("------------------------------------");
			student.display();
			System.out.println("------------------------------------");
		} else {
			System.out.println("  Student is Not Stored In Database ");
		}

	}
	@Override
	public void DeleteById() {
		System.out.println("Enter Student Id   ");
		     Optional<student> opt = repo.findById(sc.nextLong());
		     if (opt.isPresent()) {
				student student = opt.get();
				repo.delete(student);
				System.out.println("  Student is deleted from Database with id = "+student.getSid() );
			} else {
				System.out.println("  Student is Not Found In Database ");
			}
		
	}
	@Override
	public void UpdateById() {
		System.out.println("Enter Student Id   ");
	     Optional<student> opt = repo.findById(sc.nextLong());
	     if (opt.isPresent()) {
			student student = opt.get();
			 System.out.println("Enter Student Name");
			  student.setName(sc.next());
			  System.out.println("Enter Student Phone Number");
			  student.setPhone(sc.nextLong());
			  System.out.println("Enter Address Of Student");
			  student.setAddr(sc.next());
			  repo.save(student);
			System.out.println("  Student is Updated in Database with id ="+student.getSid() );
		} else {
			System.out.println("  Student is Not Found In Database ");
		}
		
	}
	@Override
	public void findallStudents() {
		List<student> students = repo.findAll();
		if (students!=null) {
			for (student student : students) {
				System.out.println("------------------------------------");
				System.out.println("------ Student Details Are ---------");
				System.out.println("------------------------------------");
				student.display();
				}
		    } 
		}
	@Override
	public void DeleteAllRecords() {
		List<student> students = repo.findAll();
		if (students!=null) {
			for (student student : students) {	
				repo.delete(student);
				System.out.println(" All Students are Removed From Database ");
			}
		}
	}
	}
