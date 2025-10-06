package com.example.demo;

import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext run = SpringApplication.run(DemoApplication.class, args);
		service ser =run.getBean(service.class);
		while (true) {
			Scanner sc =new Scanner (System.in);
	       System.out.println("=================================================");
	       System.out.println("| Welcome To Pralhad Student Details Storing Apk| ");
	       System.out.println("=================================================");
	       System.out.println("|    Function                    |     Option   |");
	       System.out.println("|-----------------------------------------------|");
	       System.out.println("| To Save Student                |      1       |");
	       System.out.println("| To Fetch Student By Id         |      2       |");
	       System.out.println("| To Delete Student By Id        |      3       |");    
	       System.out.println("| To Update Student By Id        |      4       |");
	       System.out.println("| To Fetch All Students          |      5       |");
	       System.out.println("| To Delete All Records          |      6       | ");
	       System.out.println("| To Exit From Apk               |      7       | ");
	       System.out.println("=================================================");
	       
	       int choice=sc.nextInt();
	       
	       switch (choice) {
		case 1: {
			ser.savestudent();
		}  break;
		
		case 2: {
			ser.findstudentrecord();
		}break;
		
	    case 3: {
			ser.DeleteById();
		}  break;
		
	    case 4: {
			    ser.UpdateById();
		}  break;
		
         case 5: {
			     ser.findallStudents();
		}  break;
		
         case 6: {
 			     ser.DeleteAllRecords();
 		}  break;
 		
         case 7: {
  			System.out.println("==============Thank You===============");
  		}  return;
  		
 		}}}}
	       
		
	
